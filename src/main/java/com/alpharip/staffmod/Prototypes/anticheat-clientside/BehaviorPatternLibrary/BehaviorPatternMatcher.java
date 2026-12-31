package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Finds exact contiguous occurrences of a supplied ordered label pattern. */
public final class BehaviorPatternMatcher {
    public List<BehaviorPatternMatch> find(
            List<String> observations,
            BehaviorPatternDefinition definition) {
        if (observations == null || definition == null) {
            return Collections.emptyList();
        }

        List<BehaviorPatternMatch> matches = new ArrayList<BehaviorPatternMatch>();
        List<String> labels = definition.getLabels();
        if (labels.size() > observations.size()) {
            return Collections.unmodifiableList(matches);
        }

        for (int start = 0; start <= observations.size() - labels.size(); start++) {
            boolean matched = true;
            for (int offset = 0; offset < labels.size(); offset++) {
                String observed = observations.get(start + offset);
                if (observed == null || !labels.get(offset).equals(observed.trim())) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                matches.add(new BehaviorPatternMatch(
                        definition.getId(),
                        definition.getName(),
                        start,
                        labels.size()));
            }
        }
        return Collections.unmodifiableList(matches);
    }
}
