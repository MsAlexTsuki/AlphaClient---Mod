package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/** Formats session agreement statistics as plain text. */
public final class CalibrationSessionReportFormatter {
    public String format(CalibrationSessionReport report) {
        if (report == null) throw new IllegalArgumentException("report required");
        DecimalFormat format = new DecimalFormat("0.0", DecimalFormatSymbols.getInstance(Locale.ROOT));
        CalibrationAgreementSummary a = report.getAgreement();
        StringBuilder out = new StringBuilder();
        out.append("Calibration Session: ").append(report.getTitle()).append('\n');
        out.append("Session ID: ").append(report.getSessionId()).append('\n');
        out.append("Status: ").append(report.getStatus()).append('\n');
        out.append("Assessments: ").append(a.getValidAssessments()).append(" valid, ")
                .append(a.getInvalidAssessments()).append(" invalid").append('\n');
        out.append("Mean agreement: ").append(format.format(a.getMeanAgreement())).append("%\n");
        out.append("Median agreement: ").append(format.format(a.getMedianAgreement())).append("%\n");
        out.append("Minimum agreement: ").append(format.format(a.getMinimumAgreement())).append("%\n");
        out.append("Agreement is a rubric comparison, not a staff performance or rank decision.");
        return out.toString();
    }
}