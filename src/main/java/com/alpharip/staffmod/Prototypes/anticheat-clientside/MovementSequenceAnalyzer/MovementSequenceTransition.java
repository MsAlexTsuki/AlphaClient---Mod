package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
/** Immutable adjacent sample transition; indices refer to the original insertion order. */
public final class MovementSequenceTransition {
 private final int fromIndex,toIndex;private final double from,to,delta,absoluteDelta;
 public MovementSequenceTransition(int fromIndex,double from,int toIndex,double to){this.fromIndex=fromIndex;this.toIndex=toIndex;this.from=from;this.to=to;this.delta=to-from;this.absoluteDelta=Math.abs(delta);}
 public int getFromIndex(){return fromIndex;}public int getToIndex(){return toIndex;}public double getFrom(){return from;}public double getTo(){return to;}public double getDelta(){return delta;}public double getAbsoluteDelta(){return absoluteDelta;}
}