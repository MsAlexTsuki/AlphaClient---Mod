package com.alpharip.staffmod.cpstestwithhistory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Filters newest-first history without modifying the source collection. */
public final class CpsTestHistoryFilter {
    public List<CpsTestResult> apply(List<CpsTestResult> source,
                                     CpsTestHistoryQuery query) {
        if (source == null || query == null) {
            throw new IllegalArgumentException("History and query must not be null.");
        }
        List<CpsTestResult> filtered = new ArrayList<CpsTestResult>();
        if (query.getLimit() == 0) {
            return Collections.unmodifiableList(filtered);
        }
        for (CpsTestResult result : source) {
            if (result != null && result.getCps() >= query.getMinimumCps()
                    && result.getCps() <= query.getMaximumCps()) {
                filtered.add(result);
                if (filtered.size() >= query.getLimit()) {
                    break;
                }
            }
        }
        return Collections.unmodifiableList(filtered);
    }
}
