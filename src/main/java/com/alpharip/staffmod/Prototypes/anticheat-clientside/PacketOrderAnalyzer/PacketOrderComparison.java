package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
/** Immutable comparison of two sequence snapshots' non-decreasing property and counts. */
public final class PacketOrderComparison {
 private final boolean beforeOrdered,afterOrdered;private final int beforeCount,afterCount;
 public PacketOrderComparison(boolean beforeOrdered,boolean afterOrdered,int beforeCount,int afterCount){this.beforeOrdered=beforeOrdered;this.afterOrdered=afterOrdered;this.beforeCount=beforeCount;this.afterCount=afterCount;}
 public boolean wasNonDecreasing(){return beforeOrdered;}public boolean isNonDecreasing(){return afterOrdered;}public int getBeforeCount(){return beforeCount;}public int getAfterCount(){return afterCount;}
}