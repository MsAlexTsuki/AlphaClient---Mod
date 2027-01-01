package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable session report with assessments and aggregate agreement. */
public final class CalibrationSessionReport {
    private final String id, title;
    private final CalibrationSessionStatus status;
    private final List<CalibrationAssessment> assessments;
    private final CalibrationAgreementSummary agreement;
    public CalibrationSessionReport(String id, String title, CalibrationSessionStatus status,
            List<CalibrationAssessment> assessments, CalibrationAgreementSummary agreement) {
        this.id = id; this.title = title; this.status = status;
        this.assessments = Collections.unmodifiableList(new ArrayList<CalibrationAssessment>(assessments));
        this.agreement = agreement;
    }
    public String getSessionId() { return id; }
    public String getTitle() { return title; }
    public CalibrationSessionStatus getStatus() { return status; }
    public List<CalibrationAssessment> getAssessments() { return assessments; }
    public CalibrationAgreementSummary getAgreement() { return agreement; }
}