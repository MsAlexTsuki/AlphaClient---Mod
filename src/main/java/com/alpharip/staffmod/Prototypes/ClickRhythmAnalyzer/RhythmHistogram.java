package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Immutable ordered histogram. */
public final class RhythmHistogram {
 private final List<RhythmBucket> buckets;
 public RhythmHistogram(List<RhythmBucket> buckets){this.buckets=Collections.unmodifiableList(new ArrayList<RhythmBucket>(buckets));}
 public List<RhythmBucket> getBuckets(){return buckets;}
}
