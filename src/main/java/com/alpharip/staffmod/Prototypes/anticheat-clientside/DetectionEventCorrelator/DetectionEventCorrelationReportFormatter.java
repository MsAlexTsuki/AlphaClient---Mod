package com.alpharip.staffmod.prototypes.anticheatclientside.detectioneventcorrelator;

/** Formats descriptive counts and validation diagnostics as plain text. */
public final class DetectionEventCorrelationReportFormatter {
    public String format(DetectionEventCorrelationResult result) {
        if (result == null) {
            return "Event-reference analysis: no result supplied.";
        }
        StringBuilder out = new StringBuilder("Event-reference analysis\n");
        out.append("Valid: ").append(result.isValid()).append('\n');
        if (!result.isValid()) {
            for (String message : result.getValidation().getMessages()) {
                out.append("- ").append(message).append('\n');
            }
            return out.toString();
        }
        DetectionEventCorrelationStatistics stats = result.getStatistics();
        out.append("Entries: ").append(stats.getEntryCount()).append('\n');
        out.append("Distinct references: ").append(stats.getDistinctReferenceCount()).append('\n');
        out.append("Duplicate occurrences: ")
                .append(stats.getDuplicateOccurrenceCount()).append('\n');
        out.append("Empty references: ").append(stats.getEmptyReferenceCount()).append('\n');
        out.append("Interpretation: values are opaque caller-supplied strings. ")
                .append("Counts do not establish event identity, timing, causation, ")
                .append("statistical correlation, or cheating.");
        return out.toString();
    }
}
