package com.alpharip.staffmod.staffops.ideas;
public final class LiquidMovementQuery {
 private final Double minimum,maximum;private final int sign;
 public LiquidMovementQuery(Double minimum,Double maximum,int sign){this.minimum=minimum;this.maximum=maximum;this.sign=sign;}
 public Double getMinimum(){return minimum;}public Double getMaximum(){return maximum;}public int getSign(){return sign;}
}