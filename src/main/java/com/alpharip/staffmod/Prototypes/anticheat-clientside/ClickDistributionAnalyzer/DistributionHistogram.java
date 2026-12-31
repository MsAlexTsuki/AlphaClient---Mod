package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable ordered histogram buckets. */
public final class DistributionHistogram {private final List<DistributionBucket>buckets;public DistributionHistogram(List<DistributionBucket>b){buckets=Collections.unmodifiableList(new ArrayList<DistributionBucket>(b));}public List<DistributionBucket>getBuckets(){return buckets;}}
