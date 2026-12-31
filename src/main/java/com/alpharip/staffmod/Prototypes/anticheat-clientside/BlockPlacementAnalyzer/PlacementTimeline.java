package com.alpharip.staffmod.blockplacementanalyzer;
import java.util.*;public final class PlacementTimeline {private final List<PlacementTimelineBucket> buckets;public PlacementTimeline(List<PlacementTimelineBucket> b){buckets=Collections.unmodifiableList(new ArrayList<PlacementTimelineBucket>(b));}public List<PlacementTimelineBucket> getBuckets(){return buckets;}}
