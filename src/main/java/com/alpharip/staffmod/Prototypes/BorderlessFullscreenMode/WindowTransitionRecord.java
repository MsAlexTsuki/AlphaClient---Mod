package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Immutable audit record for one attempted mode transition. */
public final class WindowTransitionRecord {
    private final WindowTransitionStatus status;
    private final String displayId;
    private final WindowMode requestedMode;
    private final long timestamp;
    private final String message;

    public WindowTransitionRecord(WindowTransitionStatus status, String displayId,
                                  WindowMode requestedMode, long timestamp, String message) {
        if (status == null || requestedMode == null || timestamp < 0) {
            throw new IllegalArgumentException("Status, requested mode, and valid timestamp are required");
        }
        this.status = status;
        this.displayId = displayId == null ? "" : displayId;
        this.requestedMode = requestedMode;
        this.timestamp = timestamp;
        this.message = message == null ? "" : message;
    }

    public WindowTransitionStatus getStatus() { return status; }
    public String getDisplayId() { return displayId; }
    public WindowMode getRequestedMode() { return requestedMode; }
    public long getTimestamp() { return timestamp; }
    public String getMessage() { return message; }
}
