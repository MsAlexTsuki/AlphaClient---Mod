package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable descriptive metrics; values are not interpreted as a cheat score. */
public final class MovementPacketStatistics {
 private final int sampleCount,transitionCount,invalidIntervalCount,nonFiniteTransitionCount;
 private final double totalDistance,meanDistance,maxDistance,meanHorizontalDistance,meanSpeed,maxSpeed;
 private final List<MovementPacketTransition> transitions;
 public MovementPacketStatistics(int sc,int tc,int invalid,int nonfinite,double total,double mean,double max,double horizontal,double speed,double maxSpeed,List<MovementPacketTransition> ts){
  sampleCount=sc;transitionCount=tc;invalidIntervalCount=invalid;nonFiniteTransitionCount=nonfinite;totalDistance=total;meanDistance=mean;maxDistance=max;meanHorizontalDistance=horizontal;meanSpeed=speed;this.maxSpeed=maxSpeed;transitions=Collections.unmodifiableList(new ArrayList<MovementPacketTransition>(ts));
 }
 public int getSampleCount(){return sampleCount;} public int getTransitionCount(){return transitionCount;}
 public int getInvalidIntervalCount(){return invalidIntervalCount;} public int getNonFiniteTransitionCount(){return nonFiniteTransitionCount;}
 public double getTotalDistance(){return totalDistance;} public double getMeanDistance(){return meanDistance;}
 public double getMaximumDistance(){return maxDistance;} public double getMeanHorizontalDistance(){return meanHorizontalDistance;}
 public double getMeanSpeedPerSecond(){return meanSpeed;} public double getMaximumSpeedPerSecond(){return maxSpeed;}
 public List<MovementPacketTransition> getTransitions(){return transitions;}
}