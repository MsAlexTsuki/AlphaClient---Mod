package com.alpharip.staffmod.clickburstanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable ordered click timeline distribution. */
public final class ClickBurstDistribution {
 private final List<ClickBurstDistributionBucket> buckets;
 public ClickBurstDistribution(List<ClickBurstDistributionBucket> b){buckets=Collections.unmodifiableList(new ArrayList<ClickBurstDistributionBucket>(b));}
 public List<ClickBurstDistributionBucket> getBuckets(){return buckets;}
}
