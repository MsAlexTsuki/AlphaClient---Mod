package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Optional filters for completed paths. */
public final class BreadcrumbPathQuery {
    private final String serverKey, nameContains;
    private final Integer dimensionId;
    public BreadcrumbPathQuery(String serverKey, Integer dimensionId, String nameContains) {
        this.serverKey = clean(serverKey); this.dimensionId = dimensionId; this.nameContains = clean(nameContains);
    }
    public String getServerKey() { return serverKey; }
    public Integer getDimensionId() { return dimensionId; }
    public String getNameContains() { return nameContains; }
    private static String clean(String value) { return value == null || value.trim().isEmpty() ? null : value.trim(); }
}
