package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Repeated ordered label sequence and its occurrence count. */
public final class BehaviorSequenceMatch {
    private final String playerId;
    private final List<String> labels;
    private final int occurrences;

    public BehaviorSequenceMatch(String playerId, List<String> labels, int occurrences) {
        this.playerId = playerId;
        this.labels = Collections.unmodifiableList(new ArrayList<String>(labels));
        this.occurrences = occurrences;
    }

    public String getPlayerId() { return playerId; }
    public List<String> getLabels() { return labels; }
    public int getOccurrences() { return occurrences; }
}
