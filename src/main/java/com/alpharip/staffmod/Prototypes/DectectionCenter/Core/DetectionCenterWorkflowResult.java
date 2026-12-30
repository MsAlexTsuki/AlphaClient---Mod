package com.alpharip.staffmod.detectioncenter.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable result returned by one Detection Center workflow execution. */
public final class DetectionCenterWorkflowResult {
    public static final String ALERT_CREATED = "ALERT_CREATED";
    public static final String FILTERED = "FILTERED";
    public static final String BLOCKED = "BLOCKED";
    public static final String DUPLICATE = "DUPLICATE";
    public static final String COOLDOWN = "COOLDOWN";
    public static final String SUPPRESSED = "SUPPRESSED";
    public static final String REJECTED = "REJECTED";

    private final String status;
    private final String reason;
    private final String fingerprint;
    private final String severity;
    private final String destination;
    private final int occurrenceCount;
    private final List<String> completedStages;

    DetectionCenterWorkflowResult(String status, String reason, String fingerprint,
            String severity, String destination, int occurrenceCount, List<String> completedStages) {
        this.status = status;
        this.reason = reason;
        this.fingerprint = fingerprint;
        this.severity = severity;
        this.destination = destination;
        this.occurrenceCount = occurrenceCount;
        this.completedStages = Collections.unmodifiableList(new ArrayList<String>(
                completedStages == null ? Collections.<String>emptyList() : completedStages));
    }

    public String getStatus() { return status; }
    public String getReason() { return reason; }
    public String getFingerprint() { return fingerprint; }
    public String getSeverity() { return severity; }
    public String getDestination() { return destination; }
    public int getOccurrenceCount() { return occurrenceCount; }
    public List<String> getCompletedStages() { return completedStages; }
    public boolean isAlertCreated() { return ALERT_CREATED.equals(status); }
}
