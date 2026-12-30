package com.alpharip.staffmod.staffops.ideas;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Descriptive counts derived from supplied interaction records. */
public final class InteractionStatistics {
    private final int interactionCount;
    private final int blankActorCount;
    private final int blankTargetCount;
    private final int blankKindCount;
    private final int timestampRegressionCount;
    private final boolean hasTimestampRange;
    private final long earliestTimestampMillis;
    private final long latestTimestampMillis;
    private final Map<String, Integer> actorCounts;
    private final Map<String, Integer> targetCounts;
    private final Map<String, Integer> kindCounts;

    public InteractionStatistics(int interactionCount, int blankActorCount,
            int blankTargetCount, int blankKindCount, int timestampRegressionCount,
            boolean hasTimestampRange, long earliestTimestampMillis,
            long latestTimestampMillis, Map<String, Integer> actorCounts,
            Map<String, Integer> targetCounts, Map<String, Integer> kindCounts) {
        this.interactionCount = interactionCount;
        this.blankActorCount = blankActorCount;
        this.blankTargetCount = blankTargetCount;
        this.blankKindCount = blankKindCount;
        this.timestampRegressionCount = timestampRegressionCount;
        this.hasTimestampRange = hasTimestampRange;
        this.earliestTimestampMillis = earliestTimestampMillis;
        this.latestTimestampMillis = latestTimestampMillis;
        this.actorCounts = immutableCopy(actorCounts);
        this.targetCounts = immutableCopy(targetCounts);
        this.kindCounts = immutableCopy(kindCounts);
    }

    private static Map<String, Integer> immutableCopy(Map<String, Integer> source) {
        return source == null ? Collections.<String, Integer>emptyMap()
                : Collections.unmodifiableMap(new LinkedHashMap<String, Integer>(source));
    }

    public int getInteractionCount() { return interactionCount; }
    public int getBlankActorCount() { return blankActorCount; }
    public int getBlankTargetCount() { return blankTargetCount; }
    public int getBlankKindCount() { return blankKindCount; }
    public int getTimestampRegressionCount() { return timestampRegressionCount; }
    public boolean hasTimestampRange() { return hasTimestampRange; }
    public long getEarliestTimestampMillis() { return earliestTimestampMillis; }
    public long getLatestTimestampMillis() { return latestTimestampMillis; }
    public Map<String, Integer> getActorCounts() { return actorCounts; }
    public Map<String, Integer> getTargetCounts() { return targetCounts; }
    public Map<String, Integer> getKindCounts() { return kindCounts; }
}
