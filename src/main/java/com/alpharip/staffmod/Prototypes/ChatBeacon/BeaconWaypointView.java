package com.alpharip.staffmod.chatbeacon;

/** Waypoint plus optional distance from a supplied player position. */
public final class BeaconWaypointView {
    private final BeaconWaypoint waypoint;
    private final BeaconDistance distance;

    public BeaconWaypointView(BeaconWaypoint waypoint, BeaconDistance distance) {
        if (waypoint == null) {
            throw new IllegalArgumentException("Waypoint must not be null.");
        }
        this.waypoint = waypoint;
        this.distance = distance;
    }

    public BeaconWaypoint getWaypoint() { return waypoint; }
    public BeaconDistance getDistance() { return distance; }
}
