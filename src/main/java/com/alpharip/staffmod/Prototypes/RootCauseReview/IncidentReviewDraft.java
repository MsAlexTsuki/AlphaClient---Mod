package com.alpharip.staffmod.prototypes.rootcausereview;

public final class IncidentReviewDraft {
    private String title, description, directCause, impact, reporter;
    private IncidentSeverity severity = IncidentSeverity.MEDIUM;
    private IncidentRootCause rootCause = IncidentRootCause.UNKNOWN;
    public IncidentReviewDraft(String title, String description) { this.title = title; this.description = description; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getDirectCause() { return directCause; }
    public String getImpact() { return impact; }
    public String getReporter() { return reporter; }
    public IncidentSeverity getSeverity() { return severity; }
    public IncidentRootCause getRootCause() { return rootCause; }
    public IncidentReviewDraft directCause(String v) { directCause = v; return this; }
    public IncidentReviewDraft impact(String v) { impact = v; return this; }
    public IncidentReviewDraft reporter(String v) { reporter = v; return this; }
    public IncidentReviewDraft severity(IncidentSeverity v) { severity = v; return this; }
    public IncidentReviewDraft rootCause(IncidentRootCause v) { rootCause = v; return this; }
}
