package com.alpharip.staffmod.staffops.ideas;

/** Optional inclusive value bounds and sign selection for snapshot filtering. */
public final class MovementBaselineQuery {
    public enum Sign { ANY, NEGATIVE, ZERO, POSITIVE }

    private final Double minimum;
    private final Double maximum;
    private final Sign sign;

    public MovementBaselineQuery(Double minimum, Double maximum, Sign sign) {
        this.minimum = minimum;
        this.maximum = maximum;
        this.sign = sign == null ? Sign.ANY : sign;
    }

    public Double getMinimum() { return minimum; }
    public Double getMaximum() { return maximum; }
    public Sign getSign() { return sign; }
}
