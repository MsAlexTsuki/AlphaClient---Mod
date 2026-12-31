package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Server and dimension identity for isolating coordinate spaces. */
public final class BreadcrumbWorldContext {
    private final String serverKey, worldName;
    private final int dimensionId;
    public BreadcrumbWorldContext(String serverKey, int dimensionId, String worldName) {
        if (serverKey == null || serverKey.trim().isEmpty()) throw new IllegalArgumentException("serverKey is required.");
        this.serverKey = serverKey.trim();
        this.dimensionId = dimensionId;
        this.worldName = worldName == null ? "" : worldName.trim();
    }
    public String getServerKey() { return serverKey; }
    public String getWorldName() { return worldName; }
    public int getDimensionId() { return dimensionId; }
    public boolean sameWorld(BreadcrumbWorldContext other) {
        return other != null && dimensionId == other.dimensionId && serverKey.equals(other.serverKey)
                && worldName.equals(other.worldName);
    }
}
