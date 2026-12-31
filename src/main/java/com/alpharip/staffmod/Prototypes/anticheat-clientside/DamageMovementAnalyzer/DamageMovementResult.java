package com.alpharip.staffmod.prototypes.anticheatclientside.damagemovementanalyzer;
/** One immutable analysis outcome. */
public final class DamageMovementResult {
 private final int index; private final double value,deltaFromPrevious; private final boolean significant;
 public DamageMovementResult(int index,double value,double delta,boolean significant){this.index=index;this.value=value;deltaFromPrevious=delta;this.significant=significant;}
 public int getIndex(){return index;} public double getValue(){return value;} public double getDeltaFromPrevious(){return deltaFromPrevious;} public boolean isSignificant(){return significant;}
}
