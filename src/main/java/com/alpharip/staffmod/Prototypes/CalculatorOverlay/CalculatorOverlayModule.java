package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

/** Composition root for a standalone, local-only calculator prototype. */
public final class CalculatorOverlayModule {
    private final CalcController controller;
    public CalculatorOverlayModule() { controller = new CalcController(CalcSettings.defaults()); }
    public CalcController getController() { return controller; }
    public CalcSnapshot snapshot() { return new CalcSnapshot(true, controller.getHistory()); }
}