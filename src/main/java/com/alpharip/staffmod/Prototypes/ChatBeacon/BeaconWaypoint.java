package com.alpharip.staffmod.chatbeacon;

/** Immutable named destination with source message and capture metadata. */
public final class BeaconWaypoint {
    private final String id;
    private final String name;
    private final BeaconCoordinate coordinate;
    private final String sourceMessage;
    private final long createdAtMillis;

    public BeaconWaypoint(String id, String name, BeaconCoordinate coordinate,
                          String sourceMessage, long createdAtMillis) {
        if (id == null || id.trim().isEmpty() || name == null
                || name.trim().isEmpty() || coordinate == null
                || createdAtMillis < 0L) {
            throw new IllegalArgumentException("Invalid waypoint fields.");
        }
        this.id = id;
        this.name = name;
        this.coordinate = coordinate;
        this.sourceMessage = sourceMessage == null ? "" : sourceMessage;
        this.createdAtMillis = createdAtMillis;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public BeaconCoordinate getCoordinate() { return coordinate; }
    public String getSourceMessage() { return sourceMessage; }
    public long getCreatedAtMillis() { return createdAtMillis; }

    public BeaconWaypoint withName(String nextName) {
        return new BeaconWaypoint(id, nextName, coordinate, sourceMessage, createdAtMillis);
    }
}
