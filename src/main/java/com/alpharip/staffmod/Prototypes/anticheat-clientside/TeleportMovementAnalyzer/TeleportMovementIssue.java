package com.alpharip.staffmod.staffops.ideas;

/** One stable, machine-readable validation diagnostic. */
public final class TeleportMovementIssue {
    private final String code;
    private final String message;
    private final int sampleIndex;

    public TeleportMovementIssue(String code, String message, int sampleIndex) {
        this.code = code;
        this.message = message;
        this.sampleIndex = sampleIndex;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    /** Returns -1 when the issue is not tied to an individual sample. */
    public int getSampleIndex() {
        return sampleIndex;
    }
}
