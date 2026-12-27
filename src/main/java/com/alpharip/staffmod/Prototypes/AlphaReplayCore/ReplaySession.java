package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ReplaySession {
    private final String id;
    private final String name;
    private final long startedAtMillis;
    private long endedAtMillis;
    private ReplaySessionStatus status;
    private final List<ReplayEvent> events = new ArrayList<ReplayEvent>();
    private final List<ReplayMarker> markers = new ArrayList<ReplayMarker>();

    public ReplaySession(String id, String name, long startedAtMillis) {
        if (id == null || id.trim().isEmpty() || startedAtMillis < 0L) throw new IllegalArgumentException("Invalid session");
        this.id = id;
        this.name = name == null || name.trim().isEmpty() ? "Untitled replay" : name.trim();
        this.startedAtMillis = startedAtMillis;
        this.status = ReplaySessionStatus.RECORDING;
    }
    public synchronized void addEvent(ReplayEvent event) {
        if (status != ReplaySessionStatus.RECORDING || event == null) throw new IllegalStateException("Session is not recording");
        events.add(event);
    }
    public synchronized void addMarker(ReplayMarker marker) {
        if (marker == null) throw new IllegalArgumentException("marker");
        markers.add(marker);
    }
    public synchronized void pause() { if (status == ReplaySessionStatus.RECORDING) status = ReplaySessionStatus.PAUSED; }
    public synchronized void resume() { if (status == ReplaySessionStatus.PAUSED) status = ReplaySessionStatus.RECORDING; }
    public synchronized void complete(long endedAtMillis) {
        if (endedAtMillis < startedAtMillis) throw new IllegalArgumentException("Invalid end time");
        this.endedAtMillis = endedAtMillis;
        this.status = ReplaySessionStatus.COMPLETED;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public long getStartedAtMillis() { return startedAtMillis; }
    public synchronized long getEndedAtMillis() { return endedAtMillis; }
    public synchronized ReplaySessionStatus getStatus() { return status; }
    public synchronized List<ReplayEvent> getEvents() { return Collections.unmodifiableList(new ArrayList<ReplayEvent>(events)); }
    public synchronized List<ReplayMarker> getMarkers() { return Collections.unmodifiableList(new ArrayList<ReplayMarker>(markers)); }
    public synchronized long getDurationMillis() {
        long end = endedAtMillis > 0L ? endedAtMillis : (events.isEmpty() ? startedAtMillis : startedAtMillis + events.get(events.size() - 1).getTimestampMillis());
        return Math.max(0L, end - startedAtMillis);
    }
}
