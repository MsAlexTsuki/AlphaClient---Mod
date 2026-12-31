package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
/** Optional inclusive filters for transition distance and elapsed time. */
public final class MovementPacketQuery {
 private final Double minDistance,maxDistance; private final Long minElapsed,maxElapsed;
 public MovementPacketQuery(Double minDistance,Double maxDistance,Long minElapsed,Long maxElapsed){
  if(minDistance!=null&&(!Double.isFinite(minDistance)||minDistance<0))throw new IllegalArgumentException("Invalid minimum distance.");
  if(maxDistance!=null&&(!Double.isFinite(maxDistance)||maxDistance<0))throw new IllegalArgumentException("Invalid maximum distance.");
  if(minDistance!=null&&maxDistance!=null&&minDistance>maxDistance)throw new IllegalArgumentException("Minimum distance exceeds maximum.");
  if(minElapsed!=null&&minElapsed<0||maxElapsed!=null&&maxElapsed<0)throw new IllegalArgumentException("Elapsed bounds must be non-negative.");
  if(minElapsed!=null&&maxElapsed!=null&&minElapsed>maxElapsed)throw new IllegalArgumentException("Minimum elapsed time exceeds maximum.");
  this.minDistance=minDistance;this.maxDistance=maxDistance;this.minElapsed=minElapsed;this.maxElapsed=maxElapsed;
 }
 public Double getMinDistance(){return minDistance;} public Double getMaxDistance(){return maxDistance;}
 public Long getMinElapsed(){return minElapsed;} public Long getMaxElapsed(){return maxElapsed;}
}