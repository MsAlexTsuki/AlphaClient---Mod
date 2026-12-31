package com.alpharip.staffmod.prototypes.anticheatclientside.decelerationanalyzer;
/** One immutable input observation and its index in the supplied sequence. */
public final class DecelerationSample {
 private final int index; private final double value;
 public DecelerationSample(int index,double value){this.index=index;this.value=value;}
 public int getIndex(){return index;} public double getValue(){return value;}
}
