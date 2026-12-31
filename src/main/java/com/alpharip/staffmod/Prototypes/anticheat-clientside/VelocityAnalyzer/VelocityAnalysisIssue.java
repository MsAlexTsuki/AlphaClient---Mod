package com.alpharip.staffmod.staffops.ideas;

/** One structured input or sequence validation diagnostic. */
public final class VelocityAnalysisIssue {
    private final String code;
    private final String message;
    private final int observationIndex;

    public VelocityAnalysisIssue(String code, String message, int observationIndex) {
        this.code = code;
        this.message = message;
        this.observationIndex = observationIndex;
    }
    public String getCode() { return code; }
    public String getMessage() { return message; }
    /** -1 denotes a request-level issue. */
    public int getObservationIndex() { return observationIndex; }
}
