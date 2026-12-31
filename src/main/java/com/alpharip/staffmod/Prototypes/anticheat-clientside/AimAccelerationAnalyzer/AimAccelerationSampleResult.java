package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

public final class AimAccelerationSampleResult {
    public enum Status { ACCEPTED, DISABLED, INVALID, STORAGE_REJECTED }
    private final Status status;
    private final AimAccelerationSample sample;
    private final String message;
    public AimAccelerationSampleResult(Status status, AimAccelerationSample sample, String message) {
        this.status = status; this.sample = sample; this.message = message;
    }
    public Status getStatus() { return status; }
    public AimAccelerationSample getSample() { return sample; }
    public String getMessage() { return message; }
    public boolean isAccepted() { return status == Status.ACCEPTED; }
}
