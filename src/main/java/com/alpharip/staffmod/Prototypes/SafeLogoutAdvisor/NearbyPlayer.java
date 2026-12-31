package com.alpharip.staffmod.SafeLogoutAdvisor;
public final class NearbyPlayer {
    private final String name;
    private final double distance;
    private final boolean enemy;

    public NearbyPlayer(String name, double distance, boolean enemy) {
        if (Double.isNaN(distance) || Double.isInfinite(distance) || distance < 0.0D)
            throw new IllegalArgumentException("distance");
        this.name = name == null || name.trim().isEmpty() ? "Unknown player" : name.trim();
        this.distance = distance;
        this.enemy = enemy;
    }
    public String getName() { return name; }
    public double getDistance() { return distance; }
    public boolean isEnemy() { return enemy; }
}
