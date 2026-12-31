package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
import java.math.BigInteger;
/** Immutable sequence-order summary. */
public final class PacketOrderStatistics {
 private final int count,increasing,equal,decreasing;private final Long minimum,maximum;private final BigInteger totalAdjacentDelta;
 public PacketOrderStatistics(int count,int increasing,int equal,int decreasing,Long minimum,Long maximum,BigInteger totalAdjacentDelta){this.count=count;this.increasing=increasing;this.equal=equal;this.decreasing=decreasing;this.minimum=minimum;this.maximum=maximum;this.totalAdjacentDelta=totalAdjacentDelta;}
 public int getCount(){return count;}public int getIncreasingTransitions(){return increasing;}public int getEqualTransitions(){return equal;}public int getDecreasingTransitions(){return decreasing;}public Long getMinimum(){return minimum;}public Long getMaximum(){return maximum;}public BigInteger getTotalAdjacentDelta(){return totalAdjacentDelta;}public int getTransitionCount(){return increasing+equal+decreasing;}
}