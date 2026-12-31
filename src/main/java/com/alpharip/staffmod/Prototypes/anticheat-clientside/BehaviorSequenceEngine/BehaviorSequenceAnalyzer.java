package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Counts repeated contiguous subsequences in one player's ordered observations. */
public final class BehaviorSequenceAnalyzer {
    public List<BehaviorSequenceMatch> repeated(
            String playerId,
            List<BehaviorSequenceEvent> events,
            int minimumLength,
            int maximumLength,
            int minimumOccurrences) {
        if (playerId == null || events == null || minimumLength < 1
                || maximumLength < minimumLength || minimumOccurrences < 2) {
            return Collections.emptyList();
        }

        List<String> labels = new ArrayList<String>();
        for (BehaviorSequenceEvent event : events) {
            if (event != null && playerId.equals(event.getPlayerId())) {
                labels.add(event.getLabel());
            }
        }

        Map<String, Integer> counts = new LinkedHashMap<String, Integer>();
        Map<String, List<String>> sequences = new LinkedHashMap<String, List<String>>();
        int upper = Math.min(maximumLength, labels.size());

        for (int length = minimumLength; length <= upper; length++) {
            for (int start = 0; start <= labels.size() - length; start++) {
                List<String> sequence = new ArrayList<String>(
                        labels.subList(start, start + length));
                String key = encode(sequence);
                Integer count = counts.get(key);
                counts.put(key, Integer.valueOf(count == null ? 1 : count.intValue() + 1));
                sequences.put(key, sequence);
            }
        }

        List<BehaviorSequenceMatch> result = new ArrayList<BehaviorSequenceMatch>();
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (entry.getValue().intValue() >= minimumOccurrences) {
                result.add(new BehaviorSequenceMatch(
                        playerId,
                        sequences.get(entry.getKey()),
                        entry.getValue().intValue()));
            }
        }
        return Collections.unmodifiableList(result);
    }

    private String encode(List<String> labels) {
        StringBuilder builder = new StringBuilder();
        for (String label : labels) {
            builder.append(label.length()).append(':').append(label).append('|');
        }
        return builder.toString();
    }
}
