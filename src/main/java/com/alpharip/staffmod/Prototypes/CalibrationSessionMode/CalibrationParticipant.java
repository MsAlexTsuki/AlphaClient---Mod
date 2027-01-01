package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

/** Participant identity and join time within a calibration session. */
public final class CalibrationParticipant {
    private final String id, label;
    private final long joinedAt;
    public CalibrationParticipant(String id, String label, long joinedAt) {
        if (id == null || id.trim().isEmpty() || label == null || label.trim().isEmpty() || joinedAt < 0L)
            throw new IllegalArgumentException("Valid participant identity, label, and timestamp required");
        this.id = id.trim(); this.label = label.trim(); this.joinedAt = joinedAt;
    }
    public String getParticipantId() { return id; }
    public String getDisplayLabel() { return label; }
    public long getJoinedAt() { return joinedAt; }
}