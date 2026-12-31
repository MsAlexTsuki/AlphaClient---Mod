package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
import java.math.BigInteger;
/** Immutable adjacent sequence transition; delta uses BigInteger to avoid long overflow. */
public final class PacketOrderTransition {
 private final int previousIndex,currentIndex;private final long previous,current;private final BigInteger delta;
 public PacketOrderTransition(int previousIndex,int currentIndex,long previous,long current){this.previousIndex=previousIndex;this.currentIndex=currentIndex;this.previous=previous;this.current=current;this.delta=BigInteger.valueOf(current).subtract(BigInteger.valueOf(previous));}
 public int getPreviousIndex(){return previousIndex;}public int getCurrentIndex(){return currentIndex;}public long getPrevious(){return previous;}public long getCurrent(){return current;}public BigInteger getDelta(){return delta;}
 public boolean isIncreasing(){return delta.signum()>0;}public boolean isEqual(){return delta.signum()==0;}public boolean isDecreasing(){return delta.signum()<0;}
}