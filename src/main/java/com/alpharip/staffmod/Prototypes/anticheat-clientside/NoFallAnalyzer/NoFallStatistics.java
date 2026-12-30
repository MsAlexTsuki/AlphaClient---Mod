package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
/** Immutable aggregate counts and optional finite-distance descriptive metrics. */
public final class NoFallStatistics {
 private final int total,landed,notLanded,damageReported,noDamageReported,landedWithoutDamage,damageWithoutLanding,finiteDistances;
 private final double distanceSum,averageDistance,minDistance,maxDistance;
 public NoFallStatistics(int total,int landed,int notLanded,int damageReported,int noDamageReported,int landedWithoutDamage,int damageWithoutLanding,int finiteDistances,double distanceSum,double averageDistance,double minDistance,double maxDistance){
 this.total=total;this.landed=landed;this.notLanded=notLanded;this.damageReported=damageReported;this.noDamageReported=noDamageReported;this.landedWithoutDamage=landedWithoutDamage;this.damageWithoutLanding=damageWithoutLanding;this.finiteDistances=finiteDistances;this.distanceSum=distanceSum;this.averageDistance=averageDistance;this.minDistance=minDistance;this.maxDistance=maxDistance;}
 public int getTotal(){return total;}public int getLanded(){return landed;}public int getNotLanded(){return notLanded;}public int getDamageReported(){return damageReported;}public int getNoDamageReported(){return noDamageReported;}public int getLandedWithoutDamage(){return landedWithoutDamage;}public int getDamageWithoutLanding(){return damageWithoutLanding;}public int getFiniteDistances(){return finiteDistances;}
 public double getDistanceSum(){return distanceSum;}public double getAverageDistance(){return averageDistance;}public double getMinimumDistance(){return minDistance;}public double getMaximumDistance(){return maxDistance;}
}