package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Exports only cohort-level totals; individual records are intentionally excluded. */
public final class AggregateReportCsvExporter {
    public String export(AggregateWellbeingReport report) {
        if (report == null) throw new IllegalArgumentException("A report is required.");
        return "sample_size,low,moderate,high,average_score\n"
                + report.getSampleSize() + "," + report.getLow() + ","
                + report.getModerate() + "," + report.getHigh() + ","
                + String.format(java.util.Locale.ROOT, "%.2f", report.getAverageScore()) + "\n";
    }
}
