package com.alpharip.staffmod.chatmentionalerts;

/** Combines processing status, detection output and generated alert records. */
public final class MentionDetectionResponse {
    private final MentionDetectionStatus status;
    private final MentionDetectionResult detection;
    private final int alertsCreated;
    private final String message;
    public MentionDetectionResponse(MentionDetectionStatus status, MentionDetectionResult detection,
                                    int alertsCreated, String message) {
        this.status = status;
        this.detection = detection;
        this.alertsCreated = alertsCreated;
        this.message = message == null ? "" : message;
    }
    public MentionDetectionStatus getStatus() { return status; }
    public MentionDetectionResult getDetection() { return detection; }
    public int getAlertsCreated() { return alertsCreated; }
    public String getMessage() { return message; }
}