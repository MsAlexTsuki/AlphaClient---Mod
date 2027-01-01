package com.alpharip.staffmod.chatbeacon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable projection of current settings and stored waypoint views. */
public final class BeaconWaypointSnapshot {
    private final boolean enabled;
    private final int storedCount;
    private final List<BeaconWaypointView> waypoints;

    public BeaconWaypointSnapshot(boolean enabled, int storedCount,
                                  List<BeaconWaypointView> waypoints) {
        if (storedCount < 0 || waypoints == null) {
            throw new IllegalArgumentException("Invalid waypoint snapshot.");
        }
        this.enabled = enabled;
        this.storedCount = storedCount;
        this.waypoints = Collections.unmodifiableList(
            new ArrayList<BeaconWaypointView>(waypoints)
        );
    }

    public boolean isEnabled() { return enabled; }
    public int getStoredCount() { return storedCount; }
    public List<BeaconWaypointView> getWaypoints() { return waypoints; }
}
