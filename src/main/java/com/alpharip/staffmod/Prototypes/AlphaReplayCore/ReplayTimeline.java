package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ReplayTimeline {
    private final List<ReplayEvent> events;
    private final List<ReplayMarker> markers;
    private final long durationMillis;

    public ReplayTimeline(ReplaySession session) {
        if (session == null) throw new IllegalArgumentException("session");
        this.events = Collections.unmodifiableList(new ArrayList<ReplayEvent>(session.getEvents()));
        this.markers = Collections.unmodifiableList(new ArrayList<ReplayMarker>(session.getMarkers()));
        this.durationMillis = session.getDurationMillis();
    }
    public List<ReplayEvent> getEvents() { return events; }
    public List<ReplayMarker> getMarkers() { return markers; }
    public long getDurationMillis() { return durationMillis; }
    public List<ReplayEvent> eventsBetween(long fromMillis, long toMillis) {
        List<ReplayEvent> result = new ArrayList<ReplayEvent>();
        for (ReplayEvent event : events) if (event.getTimestampMillis() >= fromMillis && event.getTimestampMillis() <= toMillis) result.add(event);
        return Collections.unmodifiableList(result);
    }
}
