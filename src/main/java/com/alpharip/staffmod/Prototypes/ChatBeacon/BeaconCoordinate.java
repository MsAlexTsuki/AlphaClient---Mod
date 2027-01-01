package com.alpharip.staffmod.chatbeacon;

/** Immutable block coordinate with an explicit indication of whether Y was supplied. */
public final class BeaconCoordinate {
    private final int x;
    private final int y;
    private final int z;
    private final boolean hasY;

    public BeaconCoordinate(int x, int y, int z, boolean hasY) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.hasY = hasY;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getZ() { return z; }
    public boolean hasY() { return hasY; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof BeaconCoordinate)) return false;
        BeaconCoordinate that = (BeaconCoordinate) other;
        return x == that.x && y == that.y && z == that.z && hasY == that.hasY;
    }

    @Override
    public int hashCode() {
        int result = x;
        result = 31 * result + y;
        result = 31 * result + z;
        return 31 * result + (hasY ? 1 : 0);
    }

    @Override
    public String toString() {
        return hasY ? x + ", " + y + ", " + z : x + ", " + z;
    }
}
