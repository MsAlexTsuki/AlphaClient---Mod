package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Typed immutable lifecycle and sampling event. */
public final class BreadcrumbRecorderEvent {
    public enum Type { STARTED, PAUSED, RESUMED, POINT_ADDED, COMPLETED, DISCARDED, WORLD_CHANGED }
    private final Type type;
    private final String sessionId;
    private final int pointCount;
    public BreadcrumbRecorderEvent(Type type, String sessionId, int pointCount) {
        if (type == null) throw new IllegalArgumentException("type is required.");
        this.type = type; this.sessionId = sessionId == null ? "" : sessionId; this.pointCount = pointCount;
    }
    public Type getType() { return type; }
    public String getSessionId() { return sessionId; }
    public int getPointCount() { return pointCount; }
}
