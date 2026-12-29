package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

/** Compatibility facade for the original AreaSurfaceCalculator idea. */
public class AreaSurfaceCalculator {
    public boolean enabled = true;
    public String targetId = "";

    private final AreaSurfaceCalculatorService service = new AreaSurfaceCalculatorService();

    public AreaSurfaceCalculatorService getService() {
        return service;
    }
}
