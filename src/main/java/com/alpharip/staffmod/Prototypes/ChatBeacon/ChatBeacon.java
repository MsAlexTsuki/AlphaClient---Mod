package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.chatbeacon.BeaconCoordinate;
import com.alpharip.staffmod.chatbeacon.BeaconCoordinateParser;
import com.alpharip.staffmod.chatbeacon.BeaconDistance;
import com.alpharip.staffmod.chatbeacon.BeaconDistanceCalculator;
import com.alpharip.staffmod.chatbeacon.BeaconPlayerPosition;

/**
 * Compatibility facade retaining the original ChatBeacon API and nested
 * Waypoint data shape. Expanded parsing and distance logic lives in the
 * standalone ChatBeacon prototype package.
 */
public final class ChatBeacon {
    public static final class Waypoint {
        public final int x;
        public final int y;
        public final int z;
        public final boolean hasY;
        public final double distance;

        public Waypoint(int x, int y, int z, boolean hasY, double distance) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.hasY = hasY;
            this.distance = distance;
        }
    }

    private final BeaconCoordinateParser parser = new BeaconCoordinateParser();
    private final BeaconDistanceCalculator distanceCalculator =
        new BeaconDistanceCalculator();

    /** Returns the first supported coordinate occurrence, matching the original API. */
    public Waypoint parseFirst(String message, double playerX,
                               double playerY, double playerZ) {
        if (message == null) {
            return null;
        }
        BeaconCoordinate coordinate = parser.parseFirst(message);
        if (coordinate == null) {
            return null;
        }
        try {
            BeaconDistance distance = distanceCalculator.calculate(
                coordinate, new BeaconPlayerPosition(playerX, playerY, playerZ)
            );
            return new Waypoint(coordinate.getX(), coordinate.getY(),
                coordinate.getZ(), coordinate.hasY(), distance.getSpatial());
        } catch (IllegalArgumentException invalidPosition) {
            return null;
        }
    }
}
