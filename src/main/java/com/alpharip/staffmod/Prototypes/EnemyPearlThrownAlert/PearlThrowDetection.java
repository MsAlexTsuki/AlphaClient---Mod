package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

/** Immutable input supplied by a future, verified Minecraft/Forge event adapter. */
public final class PearlThrowDetection {
    private final String playerName;
    private final String playerId;
    private final double x, y, z, motionX, motionY, motionZ;
    private final long detectedAtMillis;
    private final boolean friend;
    public PearlThrowDetection(String playerName, String playerId, double x, double y, double z,
            double motionX, double motionY, double motionZ, long detectedAtMillis, boolean friend) {
        this.playerName = playerName; this.playerId = playerId;
        this.x = x; this.y = y; this.z = z;
        this.motionX = motionX; this.motionY = motionY; this.motionZ = motionZ;
        this.detectedAtMillis = detectedAtMillis; this.friend = friend;
    }
    public String getPlayerName() { return playerName; }
    public String getPlayerId() { return playerId; }
    public double getX() { return x; } public double getY() { return y; } public double getZ() { return z; }
    public double getMotionX() { return motionX; } public double getMotionY() { return motionY; }
    public double getMotionZ() { return motionZ; }
    public long getDetectedAtMillis() { return detectedAtMillis; }
    public boolean isFriend() { return friend; }
}
