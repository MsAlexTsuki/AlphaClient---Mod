package com.alpharip.staffmod.staffops.ideas;

/** Optional inclusive value bounds and optional sign selection. */
public final class KnockbackMovementQuery {private final Double minimum,maximum;private final Boolean negative,zero,positive;
 public KnockbackMovementQuery(Double minimum,Double maximum,Boolean negative,Boolean zero,Boolean positive){this.minimum=minimum;this.maximum=maximum;this.negative=negative;this.zero=zero;this.positive=positive;}
 public Double getMinimum(){return minimum;}public Double getMaximum(){return maximum;}public Boolean getNegative(){return negative;}public Boolean getZero(){return zero;}public Boolean getPositive(){return positive;}
}
