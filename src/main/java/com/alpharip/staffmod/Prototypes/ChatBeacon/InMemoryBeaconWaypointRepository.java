package com.alpharip.staffmod.chatbeacon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Synchronized process-local waypoint repository. */
public final class InMemoryBeaconWaypointRepository
        implements BeaconWaypointRepository {
    private final List<BeaconWaypoint> waypoints =
        new ArrayList<BeaconWaypoint>();

    @Override
    public synchronized boolean add(BeaconWaypoint waypoint, int maximumEntries) {
        if (waypoint == null || maximumEntries < 1) {
            throw new IllegalArgumentException("Waypoint and positive limit are required.");
        }
        if (findByIdInternal(waypoint.getId()) != null
                || waypoints.size() >= maximumEntries) {
            return false;
        }
        waypoints.add(waypoint);
        return true;
    }

    @Override
    public synchronized BeaconWaypoint findById(String id) {
        return findByIdInternal(id);
    }

    private BeaconWaypoint findByIdInternal(String id) {
        if (id == null) return null;
        for (BeaconWaypoint waypoint : waypoints) {
            if (waypoint.getId().equals(id)) return waypoint;
        }
        return null;
    }

    @Override
    public synchronized List<BeaconWaypoint> snapshot() {
        return Collections.unmodifiableList(
            new ArrayList<BeaconWaypoint>(waypoints)
        );
    }

    @Override
    public synchronized boolean remove(String id) {
        if (id == null) return false;
        for (int i = 0; i < waypoints.size(); i++) {
            if (waypoints.get(i).getId().equals(id)) {
                waypoints.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public synchronized void clear() {
        waypoints.clear();
    }
}
