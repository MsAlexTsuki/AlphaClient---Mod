package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
/** A pairwise transition retaining its source sample indices and timestamps. */
public final class MovementPacketTransition {
 private final int fromIndex,toIndex; private final long fromTimestamp,toTimestamp; private final MovementPacketVector vector;
 public MovementPacketTransition(int fromIndex,int toIndex,long fromTimestamp,long toTimestamp,MovementPacketVector vector){
  this.fromIndex=fromIndex;this.toIndex=toIndex;this.fromTimestamp=fromTimestamp;this.toTimestamp=toTimestamp;this.vector=vector;
 }
 public int getFromIndex(){return fromIndex;} public int getToIndex(){return toIndex;}
 public long getFromTimestamp(){return fromTimestamp;} public long getToTimestamp(){return toTimestamp;}
 public MovementPacketVector getVector(){return vector;}
}