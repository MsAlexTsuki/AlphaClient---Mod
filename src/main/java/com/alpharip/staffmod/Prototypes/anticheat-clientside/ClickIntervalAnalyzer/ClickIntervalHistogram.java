package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
public final class ClickIntervalHistogram {
 private final List<ClickIntervalBucket> buckets;
 public ClickIntervalHistogram(List<ClickIntervalBucket> buckets){this.buckets=Collections.unmodifiableList(new ArrayList<ClickIntervalBucket>(buckets));}
 public List<ClickIntervalBucket> getBuckets(){return buckets;}
}