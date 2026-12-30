package com.alpharip.staffmod.clickanalyzer;
import java.util.*;public final class ClickDistribution {private final List<ClickDistributionBucket> buckets;public ClickDistribution(List<ClickDistributionBucket> b){buckets=Collections.unmodifiableList(new ArrayList<ClickDistributionBucket>(b));}public List<ClickDistributionBucket> getBuckets(){return buckets;}}
