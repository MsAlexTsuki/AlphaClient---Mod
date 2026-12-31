package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncorrelationengine;

/** Converts a correlation result into plain-text diagnostic output. */
public final class DetectionCorrelationReportFormatter {
    public String format(DetectionCorrelationResult result) {
        if (result == null) {
            return "Detection correlation analysis: no result supplied.";
        }
        StringBuilder out = new StringBuilder();
        out.append("Detection correlation analysis\n");
        out.append("Valid: ").append(result.isValid()).append('\n');
        if (!result.isValid()) {
            for (String message : result.getValidation().getMessages()) {
                out.append("- ").append(message).append('\n');
            }
            return out.toString();
        }
        DetectionCorrelationStatistics stats = result.getStatistics();
        out.append("Groups: ").append(stats.getGroupCount()).append('\n');
        out.append("Signals: ").append(stats.getSignalCount()).append('\n');
        out.append("Unique labels: ").append(stats.getUniqueLabelCount()).append('\n');
        out.append("Repeated label occurrences: ")
                .append(stats.getRepeatedLabelCount()).append('\n');
        out.append("Largest group: ").append(stats.getLargestGroupSize()).append('\n');
        out.append("Interpretation: shared keys group labels supplied by the caller; ")
                .append("this report does not establish that the signals are causally ")
                .append("related or indicate cheating.");
        return out.toString();
    }
}
