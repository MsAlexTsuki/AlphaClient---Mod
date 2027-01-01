package com.alpharip.staffmod.Prototypes.CallWheel;

/** Immutable outcome of a callout delivery attempt. */
public final class CallWheelDeliveryResult {
    private final boolean accepted;
    private final String message;
    private final CallWheelAction action;
    public CallWheelDeliveryResult(boolean accepted, String message, CallWheelAction action) {
        this.accepted = accepted; this.message = message == null ? "" : message; this.action = action;
    }
    public boolean isAccepted() { return accepted; }
    public String getMessage() { return message; }
    public CallWheelAction getAction() { return action; }
}