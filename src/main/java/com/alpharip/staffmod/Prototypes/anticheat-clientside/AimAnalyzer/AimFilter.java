package com.alpharip.staffmod.Prototypes.AimAnalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Applies source/time filtering and chronological ordering. */
public final class AimFilter {
    private AimFilter() { }
    public static List<AimSample> apply(List<AimSample> input, AimQuery query) {
        if (input == null || query == null) return Collections.emptyList();
        List<AimSample> result = new ArrayList<AimSample>();
        for (AimSample sample : input) {
            if (sample == null) continue;
            if (query.getSourceId() != null && !query.getSourceId().equals(sample.getSourceId())) continue;
            if (sample.getTimestampMillis() < query.getStartMillis()
                    || sample.getTimestampMillis() > query.getEndMillis()) continue;
            result.add(sample);
        }
        Collections.sort(result, new Comparator<AimSample>() {
            @Override public int compare(AimSample a, AimSample b) {
                int time = Long.compare(a.getTimestampMillis(), b.getTimestampMillis());
                return time != 0 ? time : a.getSourceId().compareTo(b.getSourceId());
            }
        });
        return Collections.unmodifiableList(result);
    }
}