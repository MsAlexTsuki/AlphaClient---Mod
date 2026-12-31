package com.alpharip.staffmod.prototypes.anticheatclientside.evidencedetectionmarker;

/** Formats structural marker review output; it does not produce enforcement advice. */
public final class EvidenceDetectionMarkerReportFormatter {
    public String format(EvidenceDetectionMarkerSnapshot snapshot, EvidenceDetectionMarkerResult result) {
        if (snapshot == null || result == null) {
            return "Evidence detection marker review: no complete input supplied.";
        }

        StringBuilder report = new StringBuilder("Evidence detection marker review\n");
        report.append("Detector: ").append(snapshot.getDetector()).append('\n');
        report.append("Description: ").append(snapshot.getDescription()).append('\n');
        report.append("Confidence: ").append(snapshot.getConfidence()).append('\n');
        report.append("Timestamp (ms): ").append(snapshot.getTimestampMillis()).append('\n');

        if (result.getValidation() == null || !result.getValidation().isValid()) {
            report.append("Structural status: INVALID\n");
            if (result.getValidation() != null) {
                for (String issue : result.getValidation().getIssues()) {
                    report.append("- ").append(issue).append('\n');
                }
            }
            return report.toString();
        }

        EvidenceDetectionMarkerStatistics stats = result.getStatistics();
        report.append("Structural status: VALID\n");
        report.append("Detector label length: ").append(stats.getDetectorLabelLength()).append('\n');
        report.append("Description length: ").append(stats.getDescriptionLength()).append('\n');
        report.append("Confidence finite: ").append(stats.isConfidenceFinite()).append('\n');
        report.append("Confidence within [0,1]: ").append(stats.isConfidenceWithinUnitInterval()).append('\n');
        report.append("Timestamp non-negative: ").append(stats.isTimestampNonNegative()).append('\n');
        report.append("Note: marker metadata and confidence do not independently prove cheating.");
        return report.toString();
    }
}
