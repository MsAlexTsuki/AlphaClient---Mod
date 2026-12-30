package com.alpharip.staffmod.staffops.ideas;

/** Formats validation and descriptive statistics; it does not produce a cheat verdict. */
public final class MovementBaselineReportFormatter {
    public String format(MovementBaselineAnalysisResult result) {
        StringBuilder report = new StringBuilder();
        if (result == null) { return "Movement baseline analysis: no result supplied."; }
        report.append("Movement baseline analysis").append('\n');
        MovementBaselineValidation validation = result.getValidation();
        report.append("Validation: ").append(validation != null && validation.isValid() ? "valid" : "invalid").append('\n');
        if (validation != null) {
            for (String message : validation.getMessages()) {
                report.append("- ").append(message).append('\n');
            }
        }
        MovementBaselineStatistics statistics = result.getStatistics();
        if (statistics == null) {
            report.append("Statistics: unavailable.");
            return report.toString();
        }
        report.append("Samples: ").append(statistics.getCount()).append('\n');
        report.append("Minimum / maximum: ").append(statistics.getMinimum()).append(" / ")
                .append(statistics.getMaximum()).append('\n');
        report.append("Mean / median: ").append(statistics.getMean()).append(" / ")
                .append(statistics.getMedian()).append('\n');
        report.append("Population standard deviation: ")
                .append(statistics.getPopulationStandardDeviation()).append('\n');
        report.append("Adjacent rising / falling / equal: ")
                .append(statistics.getRisingTransitions()).append(" / ")
                .append(statistics.getFallingTransitions()).append(" / ")
                .append(statistics.getEqualTransitions()).append('\n');
        report.append("Average absolute adjacent change: ")
                .append(statistics.getAverageAbsoluteChange()).append('\n');
        report.append("Interpretation: caller-supplied scalar values only; no movement units or cheat verdict are defined.");
        return report.toString();
    }
}
