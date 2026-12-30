package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
/** Optional inclusive timestamp and finite fall-distance filters. */
public final class NoFallQuery {
 private final Long fromMillis,toMillis;private final Double minimumDistance,maximumDistance;private final Boolean landed,damageReported;
 public NoFallQuery(Long fromMillis,Long toMillis,Double minimumDistance,Double maximumDistance,Boolean landed,Boolean damageReported){
  if(fromMillis!=null&&toMillis!=null&&fromMillis>toMillis)throw new IllegalArgumentException("Start timestamp exceeds end timestamp.");
  check(minimumDistance);check(maximumDistance);if(minimumDistance!=null&&maximumDistance!=null&&minimumDistance>maximumDistance)throw new IllegalArgumentException("Minimum distance exceeds maximum.");
  this.fromMillis=fromMillis;this.toMillis=toMillis;this.minimumDistance=minimumDistance;this.maximumDistance=maximumDistance;this.landed=landed;this.damageReported=damageReported;
 }
 private static void check(Double d){if(d!=null&&(Double.isNaN(d)||Double.isInfinite(d)))throw new IllegalArgumentException("Distance bounds must be finite.");}
 public Long getFromMillis(){return fromMillis;}public Long getToMillis(){return toMillis;}public Double getMinimumDistance(){return minimumDistance;}public Double getMaximumDistance(){return maximumDistance;}public Boolean getLanded(){return landed;}public Boolean getDamageReported(){return damageReported;}
}