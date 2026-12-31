package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

public final class SurfaceEvent {
    private final SurfaceEventType type;
    private final String polygonId;
    private final long timestamp;
    public SurfaceEvent(SurfaceEventType type, String polygonId, long timestamp) {
        this.type = type; this.polygonId = polygonId; this.timestamp = timestamp;
    }
    public SurfaceEventType getType() { return type; }
    public String getPolygonId() { return polygonId; }
    public long getTimestamp() { return timestamp; }
}
