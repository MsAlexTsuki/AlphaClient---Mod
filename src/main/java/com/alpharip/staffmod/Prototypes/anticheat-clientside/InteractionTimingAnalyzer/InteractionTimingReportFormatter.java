package com.alpharip.staffmod.staffops.ideas;

import java.util.Map;

/** Creates a readable report while explicitly avoiding invented timing semantics. */
public final class InteractionTimingReportFormatter {
    public String format(InteractionTimingAnalysisResult result) {
        StringBuilder out = new StringBuilder("Interaction timing analysis\n");
        if (result == null) {
            return out.append("Status: invalid\nReason: result is missing.").toString();
        }
        if (!result.isValid()) {
            out.append("Status: invalid\n");
            for (String issue : result.getValidation().getIssues())
                out.append("- ").append(issue).append('\n');
            return out.toString();
        }
        InteractionTimingStatistics s = result.getStatistics();
        out.append("Status: valid\n");
        if (s == null) {
            return out.append("Samples: 0\nNo timing statistics are available.").toString();
        }
        out.append("Samples: ").append(s.getCount()).append('\n')
           .append("Minimum: ").append(s.getMinimum()).append('\n')
           .append("Maximum: ").append(s.getMaximum()).append('\n')
           .append("Average: ").append(s.getAverage()).append('\n')
           .append("Median: ").append(s.getMedian()).append('\n')
           .append("P90 (nearest rank): ").append(s.getP90()).append('\n')
           .append("P95 (nearest rank): ").append(s.getP95()).append('\n')
           .append("Population standard deviation: ")
           .append(s.getPopulationStandardDeviation()).append('\n')
           .append("Zero samples: ").append(s.getZeroCount()).append('\n')
           .append("Positive samples: ").append(s.getPositiveCount()).append('\n')
           .append("Non-decreasing adjacent pairs: ")
           .append(s.getNonDecreasingAdjacentPairs()).append('\n')
           .append("Decreasing adjacent pairs: ")
           .append(s.getDecreasingAdjacentPairs()).append('\n')
           .append("Average adjacent difference: ")
           .append(s.getAverageAdjacentDifference()).append('\n')
           .append("Histogram bucket counts:").append('\n');
        for (Map.Entry<Integer, Integer> entry : s.getHistogram().entrySet())
            out.append("- Bucket ").append(entry.getKey()).append(": ")
               .append(entry.getValue()).append('\n');
        out.append("Note: units, event meaning, expected timing, and suspicious thresholds ")
           .append("are not defined by the source. These statistics are not a cheat verdict.");
        return out.toString();
    }
}
