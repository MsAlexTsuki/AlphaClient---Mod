package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable interval histogram. */
public final class ClickIntervalDistribution {
 private final List<ClickIntervalDistributionBucket> buckets;
 public ClickIntervalDistribution(List<ClickIntervalDistributionBucket> buckets){this.buckets=Collections.unmodifiableList(new ArrayList<ClickIntervalDistributionBucket>(buckets));}
 public List<ClickIntervalDistributionBucket> getBuckets(){return buckets;}
}
