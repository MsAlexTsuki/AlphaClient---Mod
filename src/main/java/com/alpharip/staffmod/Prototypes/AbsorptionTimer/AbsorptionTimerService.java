package com.alpharip.staffmod.absorptiontimer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class AbsorptionTimerService {
    private final AbsorptionTimerRepository repository;
    private final AbsorptionTimerHistoryRepository history;
    private final AbsorptionTimerClock clock;
    private final AbsorptionTimerCalculator calculator = new AbsorptionTimerCalculator();
    private AbsorptionTimerSettings settings;

    public AbsorptionTimerService(AbsorptionTimerSettings settings,
            AbsorptionTimerRepository repository,
            AbsorptionTimerHistoryRepository history, AbsorptionTimerClock clock) {
        if (settings == null || repository == null || history == null || clock == null) {
            throw new IllegalArgumentException("Settings, repositories and clock are required.");
        }
        AbsorptionTimerSettingsValidation validation =
            new AbsorptionTimerSettingsValidator().validate(settings);
        if (!validation.isValid()) {
            throw new IllegalArgumentException(validation.getErrors().toString());
        }
        this.settings = settings;
        this.repository = repository;
        this.history = history;
        this.clock = clock;
    }

    public synchronized AbsorptionTimerResult track(AbsorptionEffect effect) {
        if (!settings.isEnabled()) {
            return result(AbsorptionTimerResultCode.INVALID_INPUT, effect, "Feature is disabled.");
        }
        if (!valid(effect)) {
            return result(AbsorptionTimerResultCode.INVALID_INPUT, effect, "Effect data is invalid.");
        }
        AbsorptionTimerEntry existing = repository.get(effect.getId());
        if (existing == null && repository.size() >= settings.getMaximumTrackedEffects()) {
            return result(AbsorptionTimerResultCode.CAPACITY_REACHED, effect, "Timer capacity reached.");
        }
        AbsorptionTimerEntry entry = new AbsorptionTimerEntry(effect, false, 0L, 0L);
        boolean added = repository.put(entry);
        record(effect, added ? "STARTED" : "UPDATED");
        return result(added ? AbsorptionTimerResultCode.STARTED
            : AbsorptionTimerResultCode.UPDATED, effect, "Effect timer stored.");
    }

    public synchronized AbsorptionTimerResult pause(String id) {
        AbsorptionTimerEntry entry = repository.get(id);
        if (entry == null) { return result(AbsorptionTimerResultCode.NOT_FOUND, id, "Timer not found."); }
        if (entry.isPaused()) { return result(AbsorptionTimerResultCode.PAUSED, id, "Timer already paused."); }
        repository.put(new AbsorptionTimerEntry(entry.getEffect(), true,
            clock.nowMillis(), entry.getAccumulatedPauseMillis()));
        record(entry.getEffect(), "PAUSED");
        return result(AbsorptionTimerResultCode.PAUSED, id, "Timer paused.");
    }

    public synchronized AbsorptionTimerResult resume(String id) {
        AbsorptionTimerEntry entry = repository.get(id);
        if (entry == null) { return result(AbsorptionTimerResultCode.NOT_FOUND, id, "Timer not found."); }
        if (!entry.isPaused()) { return result(AbsorptionTimerResultCode.RESUMED, id, "Timer is not paused."); }
        long pauseDuration = Math.max(0L, clock.nowMillis() - entry.getPausedAtMillis());
        long accumulated = safeAdd(entry.getAccumulatedPauseMillis(), pauseDuration);
        repository.put(new AbsorptionTimerEntry(entry.getEffect(), false, 0L, accumulated));
        record(entry.getEffect(), "RESUMED");
        return result(AbsorptionTimerResultCode.RESUMED, id, "Timer resumed.");
    }

    public synchronized AbsorptionTimerResult remove(String id) {
        AbsorptionTimerEntry entry = repository.get(id);
        if (entry == null) { return result(AbsorptionTimerResultCode.NOT_FOUND, id, "Timer not found."); }
        repository.remove(id);
        record(entry.getEffect(), "REMOVED");
        return result(AbsorptionTimerResultCode.REMOVED, id, "Timer removed.");
    }

    public synchronized void expireAndPrune() {
        if (settings.isRetainExpired()) { return; }
        long now = clock.nowMillis();
        for (AbsorptionTimerEntry entry : repository.getAll()) {
            if (!entry.isPaused() && calculator.remainingMillis(entry, now) == 0L) {
                repository.remove(entry.getEffect().getId());
                record(entry.getEffect(), "EXPIRED");
            }
        }
    }

    public synchronized List<AbsorptionTimerView> getViews() {
        long now = clock.nowMillis();
        List<AbsorptionTimerView> views = new ArrayList<AbsorptionTimerView>();
        for (AbsorptionTimerEntry entry : repository.getAll()) {
            long remaining = calculator.remainingMillis(entry, now);
            AbsorptionEffectState state;
            if (entry.isPaused()) { state = AbsorptionEffectState.PAUSED; }
            else if (remaining == 0L) { state = AbsorptionEffectState.EXPIRED; }
            else if (remaining <= settings.getWarningThresholdMillis()) {
                state = AbsorptionEffectState.WARNING;
            } else { state = AbsorptionEffectState.ACTIVE; }
            views.add(new AbsorptionTimerView(entry, state, remaining,
                calculator.progress(entry, now)));
        }
        Collections.sort(views, new Comparator<AbsorptionTimerView>() {
            public int compare(AbsorptionTimerView left, AbsorptionTimerView right) {
                return Long.compare(left.getRemainingMillis(), right.getRemainingMillis());
            }
        });
        return Collections.unmodifiableList(views);
    }

    public synchronized AbsorptionTimerSnapshot snapshot() {
        return new AbsorptionTimerSnapshot(settings, getViews(), history.getAll());
    }

    public synchronized void updateSettings(AbsorptionTimerSettings next) {
        AbsorptionTimerSettingsValidation validation =
            new AbsorptionTimerSettingsValidator().validate(next);
        if (!validation.isValid()) {
            throw new IllegalArgumentException(validation.getErrors().toString());
        }
        settings = next;
    }

    public synchronized void clear() {
        repository.clear();
        history.add(new AbsorptionTimerRecord(clock.nowMillis(), null, null, "CLEARED"),
            settings.getMaximumHistoryEntries());
    }

    private boolean valid(AbsorptionEffect effect) {
        return effect != null && effect.getId() != null && !effect.getId().trim().isEmpty()
            && effect.getId().length() <= 128
            && effect.getPlayerId() != null && !effect.getPlayerId().trim().isEmpty()
            && effect.getType() != null && effect.getStartedAtMillis() >= 0L
            && effect.getExpiresAtMillis() > effect.getStartedAtMillis()
            && effect.getAmplifier() >= 0;
    }

    private void record(AbsorptionEffect effect, String event) {
        history.add(new AbsorptionTimerRecord(clock.nowMillis(),
            effect.getId(), effect.getPlayerId(), event), settings.getMaximumHistoryEntries());
    }

    private AbsorptionTimerResult result(AbsorptionTimerResultCode code,
            AbsorptionEffect effect, String message) {
        return result(code, effect == null ? null : effect.getId(), message);
    }

    private AbsorptionTimerResult result(AbsorptionTimerResultCode code,
            String id, String message) {
        return new AbsorptionTimerResult(code, id, message);
    }

    private long safeAdd(long left, long right) {
        if (right > 0L && left > Long.MAX_VALUE - right) { return Long.MAX_VALUE; }
        return left + right;
    }
}