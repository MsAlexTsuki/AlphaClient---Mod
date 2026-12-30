package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Immutable descriptive timing statistics and distribution summaries. */
public final class InteractionTimingStatistics {
    private final int count;
    private final long minimum;
    private final long maximum;
    private final double average;
    private final double median;
    private final long p90;
    private final long p95;
    private final double populationStandardDeviation;
    private final int zeroCount;
    private final int positiveCount;
    private final int nonDecreasingAdjacentPairs;
    private final int decreasingAdjacentPairs;
    private final double averageAdjacentDifference;
    private final Map<Integer, Integer> histogram;
    private final List<Long> sortedSamples;

    public InteractionTimingStatistics(int count, long minimum, long maximum,
            double average, double median, long p90, long p95,
            double populationStandardDeviation, int zeroCount, int positiveCount,
            int nonDecreasingAdjacentPairs, int decreasingAdjacentPairs,
            double averageAdjacentDifference, Map<Integer, Integer> histogram,
            List<Long> sortedSamples) {
        this.count = count;
        this.minimum = minimum;
        this.maximum = maximum;
        this.average = average;
        this.median = median;
        this.p90 = p90;
        this.p95 = p95;
        this.populationStandardDeviation = populationStandardDeviation;
        this.zeroCount = zeroCount;
        this.positiveCount = positiveCount;
        this.nonDecreasingAdjacentPairs = nonDecreasingAdjacentPairs;
        this.decreasingAdjacentPairs = decreasingAdjacentPairs;
        this.averageAdjacentDifference = averageAdjacentDifference;
        this.histogram = histogram == null ? Collections.<Integer, Integer>emptyMap()
                : Collections.unmodifiableMap(new LinkedHashMap<Integer, Integer>(histogram));
        this.sortedSamples = sortedSamples == null ? Collections.<Long>emptyList()
                : Collections.unmodifiableList(new ArrayList<Long>(sortedSamples));
    }

    public int getCount() { return count; }
    public long getMinimum() { return minimum; }
    public long getMaximum() { return maximum; }
    public double getAverage() { return average; }
    public double getMedian() { return median; }
    public long getP90() { return p90; }
    public long getP95() { return p95; }
    public double getPopulationStandardDeviation() { return populationStandardDeviation; }
    public int getZeroCount() { return zeroCount; }
    public int getPositiveCount() { return positiveCount; }
    public int getNonDecreasingAdjacentPairs() { return nonDecreasingAdjacentPairs; }
    public int getDecreasingAdjacentPairs() { return decreasingAdjacentPairs; }
    public double getAverageAdjacentDifference() { return averageAdjacentDifference; }
    public Map<Integer, Integer> getHistogram() { return histogram; }
    public List<Long> getSortedSamples() { return sortedSamples; }
}
