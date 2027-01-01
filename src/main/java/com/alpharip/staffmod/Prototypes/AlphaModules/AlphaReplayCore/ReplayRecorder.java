package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

import java.util.UUID;

public final class ReplayRecorder {
    private final ReplayStorage storage;
    private final ReplayClock clock;
    private final ReplaySettings settings;
    private ReplaySession current;
    private ReplayRecorderState state = ReplayRecorderState.IDLE;
    private long sequence;
    private long pausedAt;
    private long pausedDuration;
    private ReplayListener listener;

    public ReplayRecorder(ReplayStorage storage, ReplayClock clock, ReplaySettings settings) {
        if (storage == null || clock == null || settings == null) throw new IllegalArgumentException("Dependencies are required");
        this.storage = storage; this.clock = clock; this.settings = settings;
    }
    public synchronized void setListener(ReplayListener listener) { this.listener = listener; }
    public synchronized ReplaySession start(String name) {
        if (state != ReplayRecorderState.IDLE) throw new IllegalStateException("Recorder is already active");
        current = new ReplaySession(UUID.randomUUID().toString(), name, clock.currentTimeMillis());
        sequence = 0L; pausedDuration = 0L; state = ReplayRecorderState.RECORDING;
        notifyState(); return current;
    }
    public synchronized ReplayEvent record(ReplayEventType type, String name, String payload) {
        if (state != ReplayRecorderState.RECORDING || current == null) throw new IllegalStateException("Recorder is not recording");
        if (current.getEvents().size() >= settings.getMaximumEvents()) throw new IllegalStateException("Replay event limit reached");
        if (type == ReplayEventType.CHAT && !settings.isCaptureChat()) return null;
        if (type == ReplayEventType.INPUT && !settings.isCaptureInput()) return null;
        long elapsed = Math.max(0L, clock.currentTimeMillis() - current.getStartedAtMillis() - pausedDuration);
        ReplayEvent event = new ReplayEvent(sequence++, elapsed, type, name, payload);
        current.addEvent(event);
        if (listener != null) listener.onEventRecorded(event);
        return event;
    }
    public synchronized void pause() {
        if (state != ReplayRecorderState.RECORDING) return;
        pausedAt = clock.currentTimeMillis(); current.pause(); state = ReplayRecorderState.PAUSED; notifyState();
    }
    public synchronized void resume() {
        if (state != ReplayRecorderState.PAUSED) return;
        pausedDuration += Math.max(0L, clock.currentTimeMillis() - pausedAt);
        current.resume(); state = ReplayRecorderState.RECORDING; notifyState();
    }
    public synchronized ReplaySession addMarker(String label, String description) {
        if (current == null || state == ReplayRecorderState.IDLE) throw new IllegalStateException("No active replay");
        long elapsed = state == ReplayRecorderState.PAUSED
                ? Math.max(0L, pausedAt - current.getStartedAtMillis() - pausedDuration)
                : Math.max(0L, clock.currentTimeMillis() - current.getStartedAtMillis() - pausedDuration);
        current.addMarker(new ReplayMarker(UUID.randomUUID().toString(), elapsed, label, description));
        return current;
    }
    public synchronized ReplaySession stop() {
        if (current == null || state == ReplayRecorderState.IDLE) return null;
        long end = state == ReplayRecorderState.PAUSED ? pausedAt : clock.currentTimeMillis();
        current.complete(Math.max(current.getStartedAtMillis(), end - pausedDuration));
        storage.save(current);
        ReplaySession completed = current; current = null; state = ReplayRecorderState.IDLE; notifyState(); return completed;
    }
    public synchronized ReplayRecorderState getState() { return state; }
    public synchronized ReplaySession getCurrentSession() { return current; }
    private void notifyState() { if (listener != null) listener.onRecorderStateChanged(state); }
}
