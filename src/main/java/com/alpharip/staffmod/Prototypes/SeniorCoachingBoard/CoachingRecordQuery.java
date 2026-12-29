package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

/** Immutable query used by the board list and summary. */
public final class CoachingRecordQuery {
    private final CoachingRecord.Status status;
    private final String text;

    public CoachingRecordQuery(CoachingRecord.Status status, String text) {
        this.status = status;
        this.text = text == null ? "" : text.trim().toLowerCase(java.util.Locale.ROOT);
    }

    public CoachingRecord.Status getStatus() { return status; }
    public String getText() { return text; }
    public boolean matches(CoachingRecord record) {
        if (record == null || status != null && record.getStatus() != status) return false;
        if (text.isEmpty()) return true;
        return contains(record.getStaffMember()) || contains(record.getCoach())
                || contains(record.getTopic().getLabel()) || contains(record.getObservation())
                || contains(record.getActionPlan()) || contains(record.getOutcome());
    }

    private boolean contains(String value) {
        return value != null && value.toLowerCase(java.util.Locale.ROOT).contains(text);
    }
}
