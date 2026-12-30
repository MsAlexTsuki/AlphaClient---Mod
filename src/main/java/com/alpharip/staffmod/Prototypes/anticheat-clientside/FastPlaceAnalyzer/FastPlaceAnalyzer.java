package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer.FastPlaceAnalysisService;
import com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer.FastPlaceAnalysisSettings;
import com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer.FastPlaceResult;
import com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer.FastPlaceSnapshot;

/**
 * Stores supplied block-placement timestamps for later review.
 * Timestamps are accepted verbatim; this class does not observe game events.
 */
public class FastPlaceAnalyzer {
    private final List<Long> placementTimestamps = new ArrayList<Long>();

    public synchronized void recordPlacement(long timestampMillis) {
        placementTimestamps.add(Long.valueOf(timestampMillis));
    }

    public synchronized List<Long> getPlacementTimestamps() {
        return Collections.unmodifiableList(new ArrayList<Long>(placementTimestamps));
    }

    public synchronized long getLastPlacementIntervalMillis() {
        int size = placementTimestamps.size();
        return size < 2 ? -1L
                : placementTimestamps.get(size - 1).longValue()
                - placementTimestamps.get(size - 2).longValue();
    }

    public synchronized void clear() {
        placementTimestamps.clear();
    }

    /** Creates an immutable copy without sorting or normalizing the original timestamps. */
    public synchronized FastPlaceSnapshot snapshot() {
        return new FastPlaceSnapshot(placementTimestamps);
    }

    /** Reviews adjacent timestamp intervals; no fast-place threshold is applied. */
    public synchronized FastPlaceResult analyze(FastPlaceAnalysisSettings settings) {
        return new FastPlaceAnalysisService().analyze(snapshot(), settings);
    }
}
