package com.alpharip.staffmod.Prototypes.AimAnalyzer;

/** Typed result of attempting to add an aim sample. */
public final class AimSampleResult {
    public enum Status { ACCEPTED, DISABLED, INVALID_SAMPLE, STORAGE_REJECTED }
    private final Status status;
    private final String message;
    private final AimSample sample;

    private AimSampleResult(Status status, String message, AimSample sample) {
        this.status = status; this.message = message; this.sample = sample;
    }
    public static AimSampleResult of(Status status, String message, AimSample sample) {
        return new AimSampleResult(status, message, sample);
    }
    public Status getStatus() { return status; }
    public String getMessage() { return message; }
    public AimSample getSample() { return sample; }
    public boolean isAccepted() { return status == Status.ACCEPTED; }
}