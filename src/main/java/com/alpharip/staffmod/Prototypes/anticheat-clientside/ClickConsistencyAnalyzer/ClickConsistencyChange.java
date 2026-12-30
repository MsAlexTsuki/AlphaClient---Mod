package com.alpharip.staffmod.clickconsistencianalyzer;

/** Marks a material change between adjacent rolling windows, without inferring its cause. */
public final class ClickConsistencyChange {
 private final int previousWindowIndex,currentWindowIndex;private final double coefficientDelta;
 public ClickConsistencyChange(int previous,int current,double delta){previousWindowIndex=previous;currentWindowIndex=current;coefficientDelta=delta;}
 public int getPreviousWindowIndex(){return previousWindowIndex;}public int getCurrentWindowIndex(){return currentWindowIndex;}public double getCoefficientDelta(){return coefficientDelta;}
}
