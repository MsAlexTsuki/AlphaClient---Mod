package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core;

/** Non-negative whole-coin amount; fractional coins are intentionally unsupported. */
public final class CoinAmount implements Comparable<CoinAmount> {
    public static final CoinAmount ZERO = new CoinAmount(0L);
    private final long value;
    private CoinAmount(long value) { if (value < 0L) throw new IllegalArgumentException("Amount cannot be negative"); this.value = value; }
    public static CoinAmount of(long value) { return value == 0L ? ZERO : new CoinAmount(value); }
    public long value() { return value; }
    public CoinAmount plus(CoinAmount other) { return of(Math.addExact(value, require(other).value)); }
    public CoinAmount minus(CoinAmount other) {
        long amount = require(other).value;
        if (amount > value) throw new IllegalArgumentException("Insufficient amount");
        return of(value - amount);
    }
    public boolean isZero() { return value == 0L; }
    private static CoinAmount require(CoinAmount amount) { if (amount == null) throw new IllegalArgumentException("amount"); return amount; }
    @Override public int compareTo(CoinAmount other) { return Long.compare(value, require(other).value); }
    @Override public boolean equals(Object other) { return other instanceof CoinAmount && value == ((CoinAmount) other).value; }
    @Override public int hashCode() { return Long.valueOf(value).hashCode(); }
    @Override public String toString() { return Long.toString(value); }
}
