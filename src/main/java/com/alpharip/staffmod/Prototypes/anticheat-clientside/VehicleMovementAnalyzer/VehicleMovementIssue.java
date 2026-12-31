package com.alpharip.staffmod.staffops.ideas;

/** One structured validation diagnostic. */
public final class VehicleMovementIssue {
    private final String code;
    private final String message;
    private final int sampleIndex;

    public VehicleMovementIssue(String code, String message, int sampleIndex) {
        this.code = code;
        this.message = message;
        this.sampleIndex = sampleIndex;
    }

    public String getCode() { return code; }
    public String getMessage() { return message; }
    /** -1 indicates a request-level issue rather than a particular sample. */
    public int getSampleIndex() { return sampleIndex; }
}
