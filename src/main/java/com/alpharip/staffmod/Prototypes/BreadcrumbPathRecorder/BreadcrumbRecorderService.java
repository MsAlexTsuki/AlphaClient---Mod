package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import java.util.ArrayList;
import java.util.List;

/** Coordinates lifecycle, sample filtering, world isolation, events and persistence. */
public final class BreadcrumbRecorderService {
    private final BreadcrumbDistanceCalculator distances = new BreadcrumbDistanceCalculator();
    private final BreadcrumbPathStore store;
    private final BreadcrumbClock clock;
    private final List<BreadcrumbRecorderListener> listeners = new ArrayList<BreadcrumbRecorderListener>();
    private BreadcrumbRecorderSettings settings;
    private BreadcrumbRecordingSession active;
    private BreadcrumbPosition lastAccepted;
    private long lastAcceptedAt;

    public BreadcrumbRecorderService(BreadcrumbRecorderSettings settings, BreadcrumbPathStore store, BreadcrumbClock clock) {
        if (settings == null || store == null || clock == null) throw new IllegalArgumentException("Dependencies are required.");
        this.settings = settings; this.store = store; this.clock = clock;
    }
    public synchronized void addListener(BreadcrumbRecorderListener listener) {
        if (listener != null && !listeners.contains(listener)) listeners.add(listener);
    }
    public synchronized void removeListener(BreadcrumbRecorderListener listener) { listeners.remove(listener); }
    public synchronized void updateSettings(BreadcrumbRecorderSettings value) {
        if (value == null) throw new IllegalArgumentException("settings are required.");
        if (isActive()) throw new IllegalStateException("Settings cannot change during an active recording.");
        settings = value;
    }
    public synchronized BreadcrumbRecordingSession start(String name, BreadcrumbWorldContext world) {
        if (!settings.isEnabled()) throw new IllegalStateException("Breadcrumb recording is disabled.");
        if (isActive()) throw new IllegalStateException("A recording is already active.");
        active = new BreadcrumbRecordingSession(name, world, clock.nowMillis(), settings.getMaximumPoints());
        lastAccepted = null; lastAcceptedAt = 0L; emit(BreadcrumbRecorderEvent.Type.STARTED);
        return active;
    }
    public synchronized BreadcrumbSampleResult observe(BreadcrumbPosition position, BreadcrumbWorldContext world) {
        if (!settings.isEnabled()) return reject(BreadcrumbSampleDecision.DISABLED, Double.NaN);
        if (active == null || active.getStatus() != BreadcrumbRecordingStatus.RECORDING)
            return reject(BreadcrumbSampleDecision.NOT_RECORDING, Double.NaN);
        if (position == null || world == null) return reject(BreadcrumbSampleDecision.INVALID, Double.NaN);
        if (!active.getWorld().sameWorld(world)) {
            emit(BreadcrumbRecorderEvent.Type.WORLD_CHANGED);
            return reject(BreadcrumbSampleDecision.WORLD_CHANGED, Double.NaN);
        }
        long now = clock.nowMillis();
        double distance = lastAccepted == null ? Double.POSITIVE_INFINITY : distances.distance(lastAccepted, position);
        if (lastAccepted != null && distance < settings.getMinimumPointDistance())
            return reject(BreadcrumbSampleDecision.TOO_CLOSE, distance);
        if (lastAccepted != null && now - lastAcceptedAt < settings.getMinimumSampleIntervalMillis())
            return reject(BreadcrumbSampleDecision.TOO_SOON, distance);
        active.append(position, now); lastAccepted = position; lastAcceptedAt = now;
        emit(BreadcrumbRecorderEvent.Type.POINT_ADDED);
        return new BreadcrumbSampleResult(BreadcrumbSampleDecision.ACCEPTED, active.getPointCount(), distance);
    }
    public synchronized void pause() { requireActive(); active.pause(); emit(BreadcrumbRecorderEvent.Type.PAUSED); }
    public synchronized void resume() {
        requireActive(); active.resume();
        lastAccepted = null; lastAcceptedAt = 0L;
        emit(BreadcrumbRecorderEvent.Type.RESUMED);
    }
    public synchronized BreadcrumbPath complete() {
        requireActive(); active.complete(clock.nowMillis());
        BreadcrumbPath path = new BreadcrumbPath(active.getId(), active.getName(), active.getWorld(),
                active.getStartedAtMillis(), active.getEndedAtMillis(), active.getPoints());
        store.save(path); emit(BreadcrumbRecorderEvent.Type.COMPLETED); return path;
    }
    public synchronized void discard() { requireActive(); active.discard(clock.nowMillis()); emit(BreadcrumbRecorderEvent.Type.DISCARDED); }
    public synchronized BreadcrumbSessionSnapshot getActiveSnapshot() {
        return active == null ? null : new BreadcrumbSessionSnapshot(active);
    }
    public synchronized BreadcrumbRecordingSession getActiveSession() { return active; }
    public BreadcrumbPathStore getStore() { return store; }
    private boolean isActive() {
        return active != null && (active.getStatus() == BreadcrumbRecordingStatus.RECORDING
                || active.getStatus() == BreadcrumbRecordingStatus.PAUSED);
    }
    private BreadcrumbSampleResult reject(BreadcrumbSampleDecision decision, double distance) {
        if (isActive()) active.rejectSample();
        return new BreadcrumbSampleResult(decision, active == null ? 0 : active.getPointCount(), distance);
    }
    private void requireActive() { if (!isActive()) throw new IllegalStateException("There is no active recording."); }
    private void emit(BreadcrumbRecorderEvent.Type type) {
        BreadcrumbRecorderEvent event = new BreadcrumbRecorderEvent(type,
                active == null ? "" : active.getId(), active == null ? 0 : active.getPointCount());
        for (BreadcrumbRecorderListener listener : new ArrayList<BreadcrumbRecorderListener>(listeners))
            listener.onRecorderEvent(event);
    }
}
