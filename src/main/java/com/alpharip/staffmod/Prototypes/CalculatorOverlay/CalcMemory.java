package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

/** Single-value calculator memory with explicit clear state. */
public final class CalcMemory {
    private double value; private boolean populated;
    public void store(double next) {
        if (Double.isNaN(next) || Double.isInfinite(next)) throw new IllegalArgumentException("Memory value must be finite.");
        value = next; populated = true;
    }
    public double recall() { if (!populated) throw new IllegalStateException("Memory is empty."); return value; }
    public boolean isPopulated() { return populated; }
    public void clear() { value = 0.0D; populated = false; }
}