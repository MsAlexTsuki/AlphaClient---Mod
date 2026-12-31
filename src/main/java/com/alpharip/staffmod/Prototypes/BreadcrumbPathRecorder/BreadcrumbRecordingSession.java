package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import java.util.List;
import java.util.UUID;

/** Session aggregate owning lifecycle, bounded samples and counters. */
public final class BreadcrumbRecordingSession {
    private final String id = UUID.randomUUID().toString();
    private final String name;
    private final BreadcrumbWorldContext world;
    private final long startedAtMillis;
    private final BreadcrumbPointBuffer buffer;
    private long endedAtMillis, acceptedSamples, rejectedSamples;
    private BreadcrumbRecordingStatus status = BreadcrumbRecordingStatus.RECORDING;

    public BreadcrumbRecordingSession(String name, BreadcrumbWorldContext world, long startedAtMillis, int maximumPoints) {
        if (name == null || name.trim().isEmpty() || world == null || startedAtMillis < 0L) throw new IllegalArgumentException("Invalid session metadata.");
        this.name = name.trim(); this.world = world; this.startedAtMillis = startedAtMillis;
        this.buffer = new BreadcrumbPointBuffer(maximumPoints);
    }
    public synchronized BreadcrumbPoint append(BreadcrumbPosition position, long time) {
        BreadcrumbPoint point = buffer.append(position, time); acceptedSamples++; return point;
    }
    public synchronized void rejectSample() { rejectedSamples++; }
    public synchronized void pause() { require(BreadcrumbRecordingStatus.RECORDING); status = BreadcrumbRecordingStatus.PAUSED; }
    public synchronized void resume() { require(BreadcrumbRecordingStatus.PAUSED); status = BreadcrumbRecordingStatus.RECORDING; }
    public synchronized void complete(long time) {
        if (status != BreadcrumbRecordingStatus.RECORDING && status != BreadcrumbRecordingStatus.PAUSED) throw new IllegalStateException("Session is not active.");
        status = BreadcrumbRecordingStatus.COMPLETED; endedAtMillis = Math.max(startedAtMillis, time);
    }
    public synchronized void discard(long time) {
        if (status == BreadcrumbRecordingStatus.COMPLETED || status == BreadcrumbRecordingStatus.DISCARDED) throw new IllegalStateException("Session is closed.");
        status = BreadcrumbRecordingStatus.DISCARDED; endedAtMillis = Math.max(startedAtMillis, time); buffer.clear();
    }
    private void require(BreadcrumbRecordingStatus expected) {
        if (status != expected) throw new IllegalStateException("Expected " + expected + " but was " + status + ".");
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public BreadcrumbWorldContext getWorld() { return world; }
    public long getStartedAtMillis() { return startedAtMillis; }
    public synchronized long getEndedAtMillis() { return endedAtMillis; }
    public synchronized BreadcrumbRecordingStatus getStatus() { return status; }
    public synchronized List<BreadcrumbPoint> getPoints() { return buffer.snapshot(); }
    public synchronized int getPointCount() { return buffer.size(); }
    public synchronized long getAcceptedSamples() { return acceptedSamples; }
    public synchronized long getRejectedSamples() { return rejectedSamples; }
}
