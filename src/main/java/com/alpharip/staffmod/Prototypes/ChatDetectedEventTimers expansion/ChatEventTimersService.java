package com.alpharip.staffmod.chateventtimersexpansion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Coordinates manual timer creation, refresh, pause, resume, adjustment and cleanup. */
public final class ChatEventTimersService {
    private final ChatEventTimersRepository repository;
    private final ChatEventTimersValidator validator;
    private final ChatEventTimersClock clock;
    private ChatEventTimersSettings settings;

    public ChatEventTimersService() {
        this(new InMemoryChatEventTimersRepository(), new ChatEventTimersValidator(),
                new SystemChatEventTimersClock(), ChatEventTimersSettings.defaults());
    }

    public ChatEventTimersService(ChatEventTimersRepository repository,
            ChatEventTimersValidator validator, ChatEventTimersClock clock,
            ChatEventTimersSettings settings) {
        if (repository == null || validator == null || clock == null || settings == null) {
            throw new IllegalArgumentException("Dependencies cannot be null");
        }
        this.repository = repository;
        this.validator = validator;
        this.clock = clock;
        this.settings = settings;
    }

    public synchronized void setSettings(ChatEventTimersSettings value) {
        if (value == null) throw new IllegalArgumentException("settings cannot be null");
        settings = value;
        trimToCapacity();
    }

    public synchronized ChatEventTimersSettings getSettings() { return settings; }
    public ChatEventTimersRepository getRepository() { return repository; }

    public synchronized ChatEventTimersResult start(String name, long durationMillis) {
        long now = clock.nowMillis();
        if (!validator.isValidTimerInput(name, now, durationMillis, settings)) {
            return result(ChatEventTimersResultCode.INVALID_INPUT,
                    "Name, timestamp or duration is invalid", null);
        }
        if (!settings.isRetainExpiredTimers()) cleanupExpired(now);
        ChatEventTimersTimer existing = repository.get(name);
        if (existing == null && repository.snapshot().size() >= settings.getMaximumTimers()) {
            return result(ChatEventTimersResultCode.CAPACITY_REACHED,
                    "Maximum number of timers reached", null);
        }
        long end = ChatEventTimersTimer.safeAdd(now, durationMillis);
        ChatEventTimersTimer timer = new ChatEventTimersTimer(name, now, durationMillis,
                end, 0L, now, durationMillis == 0L
                        ? ChatEventTimersState.EXPIRED : ChatEventTimersState.RUNNING);
        repository.put(timer);
        return result(ChatEventTimersResultCode.SUCCESS,
                existing == null ? "Timer created" : "Timer refreshed", timer);
    }

    public synchronized ChatEventTimersResult pause(String name) {
        long now = clock.nowMillis();
        ChatEventTimersTimer timer = repository.get(name);
        if (timer == null) return missing();
        if (timer.getEffectiveState(now) == ChatEventTimersState.EXPIRED) {
            return result(ChatEventTimersResultCode.EXPIRED, "Timer has expired", timer);
        }
        if (timer.getState() == ChatEventTimersState.PAUSED) {
            return result(ChatEventTimersResultCode.ALREADY_PAUSED, "Timer is already paused", timer);
        }
        ChatEventTimersTimer paused = timer.pause(now);
        repository.put(paused);
        return result(ChatEventTimersResultCode.SUCCESS, "Timer paused", paused);
    }

    public synchronized ChatEventTimersResult resume(String name) {
        long now = clock.nowMillis();
        ChatEventTimersTimer timer = repository.get(name);
        if (timer == null) return missing();
        if (timer.getState() != ChatEventTimersState.PAUSED) {
            return result(timer.isExpired(now) ? ChatEventTimersResultCode.EXPIRED
                    : ChatEventTimersResultCode.ALREADY_RUNNING,
                    "Timer is not paused", timer);
        }
        ChatEventTimersTimer resumed = timer.resume(now);
        repository.put(resumed);
        return result(ChatEventTimersResultCode.SUCCESS, "Timer resumed", resumed);
    }

    public synchronized ChatEventTimersResult adjust(String name, long deltaMillis) {
        long now = clock.nowMillis();
        ChatEventTimersTimer timer = repository.get(name);
        if (timer == null) return missing();
        try {
            ChatEventTimersTimer adjusted = timer.adjust(now, deltaMillis);
            repository.put(adjusted);
            return result(ChatEventTimersResultCode.SUCCESS, "Timer adjusted", adjusted);
        } catch (IllegalStateException exception) {
            return result(ChatEventTimersResultCode.EXPIRED, exception.getMessage(), timer);
        }
    }

    public synchronized ChatEventTimersResult get(String name) {
        ChatEventTimersTimer timer = repository.get(name);
        return timer == null ? missing()
                : result(ChatEventTimersResultCode.SUCCESS, "Timer found", timer);
    }

    public synchronized boolean remove(String name) { return repository.remove(name); }

    /** Explicitly removes expired entries, regardless of the automatic-retention setting. */
    public synchronized int cleanupExpired() { return cleanupExpired(clock.nowMillis()); }

    public synchronized int cleanupExpired(long nowMillis) {
        if (nowMillis < 0L) throw new IllegalArgumentException("timestamp cannot be negative");
        int removed = 0;
        for (ChatEventTimersTimer timer : repository.snapshot()) {
            if (timer.isExpired(nowMillis) && repository.remove(timer.getName())) removed++;
        }
        return removed;
    }

    public synchronized List<ChatEventTimersTimer> listActive() {
        return listActive(clock.nowMillis(), ChatEventTimersSortOrder.INSERTION);
    }

    public synchronized List<ChatEventTimersTimer> listActive(long nowMillis,
            ChatEventTimersSortOrder order) {
        if (nowMillis < 0L || order == null) throw new IllegalArgumentException("Invalid list request");
        List<ChatEventTimersTimer> result = new ArrayList<ChatEventTimersTimer>();
        for (ChatEventTimersTimer timer : repository.snapshot()) {
            if (!timer.isExpired(nowMillis)) result.add(timer);
        }
        sort(result, nowMillis, order);
        return Collections.unmodifiableList(result);
    }

    public synchronized ChatEventTimersSnapshot snapshot() {
        return snapshot(clock.nowMillis());
    }

    public synchronized ChatEventTimersSnapshot snapshot(long nowMillis) {
        if (nowMillis < 0L) throw new IllegalArgumentException("timestamp cannot be negative");
        if (!settings.isRetainExpiredTimers()) cleanupExpired(nowMillis);
        return new ChatEventTimersSnapshot(nowMillis, repository.snapshot());
    }

    private void trimToCapacity() {
        List<ChatEventTimersTimer> timers = repository.snapshot();
        for (int i = 0; timers.size() > settings.getMaximumTimers(); i++) {
            repository.remove(timers.get(i).getName());
        }
    }

    private static void sort(List<ChatEventTimersTimer> timers, final long now,
            ChatEventTimersSortOrder order) {
        if (order == ChatEventTimersSortOrder.INSERTION) return;
        Collections.sort(timers, new Comparator<ChatEventTimersTimer>() {
            public int compare(ChatEventTimersTimer left, ChatEventTimersTimer right) {
                return Long.compare(left.getRemainingMillis(now), right.getRemainingMillis(now));
            }
        });
        if (order == ChatEventTimersSortOrder.REMAINING_DESCENDING) {
            Collections.reverse(timers);
        } else if (order == ChatEventTimersSortOrder.NAME_ASCENDING) {
            Collections.sort(timers, new Comparator<ChatEventTimersTimer>() {
                public int compare(ChatEventTimersTimer left, ChatEventTimersTimer right) {
                    return left.getName().compareToIgnoreCase(right.getName());
                }
            });
        }
    }

    private static ChatEventTimersResult missing() {
        return result(ChatEventTimersResultCode.NOT_FOUND, "Timer not found", null);
    }

    private static ChatEventTimersResult result(ChatEventTimersResultCode code,
            String message, ChatEventTimersTimer timer) {
        return new ChatEventTimersResult(code, message, timer);
    }
}
