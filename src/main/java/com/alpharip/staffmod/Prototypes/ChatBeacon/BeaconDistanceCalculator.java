package com.alpharip.staffmod.chatbeacon;

/** Calculates horizontal distance for 2D coordinates and 3D distance when Y exists. */
public final class BeaconDistanceCalculator {
    public BeaconDistance calculate(BeaconCoordinate target,
                                    BeaconPlayerPosition player) {
        if (target == null || player == null) {
            throw new IllegalArgumentException("Target and player position are required.");
        }
        double dx = target.getX() - player.getX();
        double dz = target.getZ() - player.getZ();
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        boolean hasY = target.hasY();
        double dy = hasY ? target.getY() - player.getY() : 0.0;
        double spatial = Math.sqrt(dx * dx + dy * dy + dz * dz);
        return new BeaconDistance(horizontal, spatial, hasY);
    }
}
