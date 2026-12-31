package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

public final class UtilityActionResult {
    public enum Status { ACCEPTED, REJECTED, UNAVAILABLE, FAILED }
    private final Status status;
    private final String message;
    private UtilityActionResult(Status status, String message) {
        this.status = status; this.message = message == null ? "" : message;
    }
    public static UtilityActionResult accepted(String message) { return new UtilityActionResult(Status.ACCEPTED, message); }
    public static UtilityActionResult rejected(String message) { return new UtilityActionResult(Status.REJECTED, message); }
    public static UtilityActionResult unavailable(String message) { return new UtilityActionResult(Status.UNAVAILABLE, message); }
    public static UtilityActionResult failed(String message) { return new UtilityActionResult(Status.FAILED, message); }
    public Status getStatus() { return status; }
    public String getMessage() { return message; }
    public boolean isAccepted() { return status == Status.ACCEPTED; }
}
