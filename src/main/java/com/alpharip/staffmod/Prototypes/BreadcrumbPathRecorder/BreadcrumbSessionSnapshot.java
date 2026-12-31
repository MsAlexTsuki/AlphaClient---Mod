package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable view of a live or closed recording session. */
public final class BreadcrumbSessionSnapshot {
    private final String sessionId;
    private final BreadcrumbRecordingStatus status;
    private final int pointCount;
    private final long acceptedSamples, rejectedSamples;
    private final List<BreadcrumbPoint> points;
    public BreadcrumbSessionSnapshot(BreadcrumbRecordingSession session) {
        if (session == null) throw new IllegalArgumentException("session is required.");
        sessionId = session.getId(); status = session.getStatus(); pointCount = session.getPointCount();
        acceptedSamples = session.getAcceptedSamples(); rejectedSamples = session.getRejectedSamples();
        points = Collections.unmodifiableList(new ArrayList<BreadcrumbPoint>(session.getPoints()));
    }
    public String getSessionId() { return sessionId; }
    public BreadcrumbRecordingStatus getStatus() { return status; }
    public int getPointCount() { return pointCount; }
    public long getAcceptedSamples() { return acceptedSamples; }
    public long getRejectedSamples() { return rejectedSamples; }
    public List<BreadcrumbPoint> getPoints() { return points; }
}
