package com.alpharip.staffmod.staffops.ideas;

/** Optional inclusive duration and finite-height range criteria. */
public final class JumpQuery {
 private final Long minimumDuration,maximumDuration;private final Double minimumHeight,maximumHeight;
 public JumpQuery(Long minimumDuration,Long maximumDuration,Double minimumHeight,Double maximumHeight){this.minimumDuration=minimumDuration;this.maximumDuration=maximumDuration;this.minimumHeight=minimumHeight;this.maximumHeight=maximumHeight;}
 public Long getMinimumDuration(){return minimumDuration;}public Long getMaximumDuration(){return maximumDuration;}public Double getMinimumHeight(){return minimumHeight;}public Double getMaximumHeight(){return maximumHeight;}
}
