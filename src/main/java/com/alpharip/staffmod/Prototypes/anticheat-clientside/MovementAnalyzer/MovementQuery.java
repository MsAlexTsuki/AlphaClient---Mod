package com.alpharip.staffmod.staffops.ideas;
public final class MovementQuery {
 private final Double minimumSpeed,maximumSpeed;private final boolean includeInvalidIntervals;
 public MovementQuery(Double min,Double max,boolean includeInvalid){minimumSpeed=min;maximumSpeed=max;includeInvalidIntervals=includeInvalid;}
 public Double getMinimumSpeed(){return minimumSpeed;}public Double getMaximumSpeed(){return maximumSpeed;}public boolean includesInvalidIntervals(){return includeInvalidIntervals;}
}