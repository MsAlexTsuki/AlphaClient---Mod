package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Immutable descriptive counts derived from supplied action records. */
public final class InventoryInteractionStatistics {
    private final int totalActions, distinctActionTypes, distinctSlots, blankActionTypes, blankDescriptions;
    private final int outOfOrderTransitions, repeatedAdjacentActions;
    private final long firstTimestampMillis, lastTimestampMillis, minimumTimestampMillis, maximumTimestampMillis;
    private final Map<String, Integer> actionTypeCounts, slotCounts;

    InventoryInteractionStatistics(int totalActions, int distinctActionTypes, int distinctSlots,
            int blankActionTypes, int blankDescriptions, int outOfOrderTransitions, int repeatedAdjacentActions,
            long firstTimestampMillis, long lastTimestampMillis, long minimumTimestampMillis, long maximumTimestampMillis,
            Map<String, Integer> actionTypeCounts, Map<String, Integer> slotCounts) {
        this.totalActions=totalActions; this.distinctActionTypes=distinctActionTypes; this.distinctSlots=distinctSlots;
        this.blankActionTypes=blankActionTypes; this.blankDescriptions=blankDescriptions;
        this.outOfOrderTransitions=outOfOrderTransitions; this.repeatedAdjacentActions=repeatedAdjacentActions;
        this.firstTimestampMillis=firstTimestampMillis; this.lastTimestampMillis=lastTimestampMillis;
        this.minimumTimestampMillis=minimumTimestampMillis; this.maximumTimestampMillis=maximumTimestampMillis;
        this.actionTypeCounts=Collections.unmodifiableMap(new LinkedHashMap<String,Integer>(actionTypeCounts));
        this.slotCounts=Collections.unmodifiableMap(new LinkedHashMap<String,Integer>(slotCounts));
    }
    public int getTotalActions(){return totalActions;}
    public int getDistinctActionTypes(){return distinctActionTypes;}
    public int getDistinctSlots(){return distinctSlots;}
    public int getBlankActionTypes(){return blankActionTypes;}
    public int getBlankDescriptions(){return blankDescriptions;}
    public int getOutOfOrderTransitions(){return outOfOrderTransitions;}
    public int getRepeatedAdjacentActions(){return repeatedAdjacentActions;}
    public long getFirstTimestampMillis(){return firstTimestampMillis;}
    public long getLastTimestampMillis(){return lastTimestampMillis;}
    public long getMinimumTimestampMillis(){return minimumTimestampMillis;}
    public long getMaximumTimestampMillis(){return maximumTimestampMillis;}
    public Map<String,Integer> getActionTypeCounts(){return actionTypeCounts;}
    public Map<String,Integer> getSlotCounts(){return slotCounts;}
}
