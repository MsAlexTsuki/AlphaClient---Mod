package com.alpharip.staffmod.chatbeacon;

import java.util.List;

/** Replaceable local storage boundary for captured waypoints. */
public interface BeaconWaypointRepository {
    boolean add(BeaconWaypoint waypoint, int maximumEntries);
    BeaconWaypoint findById(String id);
    List<BeaconWaypoint> snapshot();
    boolean remove(String id);
    void clear();
}
