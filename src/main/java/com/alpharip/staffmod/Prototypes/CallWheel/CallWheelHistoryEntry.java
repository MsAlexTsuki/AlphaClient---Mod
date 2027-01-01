package com.alpharip.staffmod.Prototypes.CallWheel;

/** Lightweight local record of an attempted callout action. */
public final class CallWheelHistoryEntry {
    private final String calloutId, message, result;
    private final long timestamp;
    public CallWheelHistoryEntry(CallWheelAction action, String result, long timestamp) {
        if (action == null || timestamp < 0L) throw new IllegalArgumentException("Action and valid timestamp required");
        this.calloutId = action.getCalloutId(); this.message = action.getMessage();
        this.result = result == null ? "" : result; this.timestamp = timestamp;
    }
    public String getCalloutId() { return calloutId; }
    public String getMessage() { return message; }
    public String getResult() { return result; }
    public long getTimestamp() { return timestamp; }
}