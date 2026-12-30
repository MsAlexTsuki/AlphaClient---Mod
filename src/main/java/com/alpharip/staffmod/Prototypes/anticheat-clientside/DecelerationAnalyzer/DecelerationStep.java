package com.alpharip.staffmod.prototypes.anticheatclientside.decelerationanalyzer;
/** First and second discrete differences at one sequence position. */
public final class DecelerationStep {
 private final int index; private final double value,change,changeOfChange; private final boolean decreasing,significantDecrease;
 public DecelerationStep(int index,double value,double change,double changeOfChange,boolean decreasing,boolean significantDecrease){this.index=index;this.value=value;this.change=change;this.changeOfChange=changeOfChange;this.decreasing=decreasing;this.significantDecrease=significantDecrease;}
 public int getIndex(){return index;} public double getValue(){return value;} public double getChange(){return change;} public double getChangeOfChange(){return changeOfChange;} public boolean isDecreasing(){return decreasing;} public boolean isSignificantDecrease(){return significantDecrease;}
}
