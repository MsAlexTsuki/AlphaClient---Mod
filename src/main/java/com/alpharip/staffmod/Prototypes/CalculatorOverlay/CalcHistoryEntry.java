package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

/** Immutable timestamped calculation record. */
public final class CalcHistoryEntry {
    private final String expression; private final double value; private final long timestamp;
    public CalcHistoryEntry(String expression, double value, long timestamp) {
        if (expression == null || expression.trim().isEmpty() || timestamp < 0L) throw new IllegalArgumentException("Invalid history entry.");
        this.expression = expression; this.value = value; this.timestamp = timestamp;
    }
    public String getExpression() { return expression; }
    public double getValue() { return value; }
    public long getTimestamp() { return timestamp; }
}