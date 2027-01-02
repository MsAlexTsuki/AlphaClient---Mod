package com.alpharip.staffmod.chatmentionalerts;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Immutable counts grouped by mention alert category. */
public final class MentionAlertStatistics {
    private final int total;
    private final Map<MentionAlertType, Integer> counts;
    public MentionAlertStatistics(int total, Map<MentionAlertType, Integer> counts) {
        this.total = total;
        this.counts = Collections.unmodifiableMap(new LinkedHashMap<MentionAlertType, Integer>(counts));
    }
    public int getTotal() { return total; }
    public Map<MentionAlertType, Integer> getCounts() { return counts; }
}