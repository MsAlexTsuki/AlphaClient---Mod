package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

public final class SurfaceQuery {
    private final String idContains;
    public SurfaceQuery(String idContains) { this.idContains = idContains == null ? "" : idContains.trim(); }
    public String getIdContains() { return idContains; }
}
