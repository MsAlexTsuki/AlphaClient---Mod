package com.alpharip.staffmod.chatbeacon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Provides deterministic alphabetical and nearest-first ordering. */
public final class BeaconWaypointSorter {
    public List<BeaconWaypointView> sortByName(List<BeaconWaypointView> values) {
        return sorted(values, new Comparator<BeaconWaypointView>() {
            @Override
            public int compare(BeaconWaypointView left, BeaconWaypointView right) {
                int name = left.getWaypoint().getName().compareToIgnoreCase(
                    right.getWaypoint().getName()
                );
                return name != 0 ? name
                    : left.getWaypoint().getId().compareTo(right.getWaypoint().getId());
            }
        });
    }

    public List<BeaconWaypointView> sortByDistance(List<BeaconWaypointView> values) {
        return sorted(values, new Comparator<BeaconWaypointView>() {
            @Override
            public int compare(BeaconWaypointView left, BeaconWaypointView right) {
                BeaconDistance a = left.getDistance();
                BeaconDistance b = right.getDistance();
                if (a == null && b == null) return 0;
                if (a == null) return 1;
                if (b == null) return -1;
                return Double.compare(a.getSpatial(), b.getSpatial());
            }
        });
    }

    private List<BeaconWaypointView> sorted(List<BeaconWaypointView> values,
                                             Comparator<BeaconWaypointView> comparator) {
        if (values == null) {
            throw new IllegalArgumentException("Waypoint views must not be null.");
        }
        List<BeaconWaypointView> result =
            new ArrayList<BeaconWaypointView>(values);
        Collections.sort(result, comparator);
        return Collections.unmodifiableList(result);
    }
}
