package com.alpharip.staffmod.chatclipboardhistory;

/** Immutable capture outcome with an optional stored entry reference. */
public final class ClipboardCaptureResult {
    private final ClipboardCaptureStatus status;
    private final String message;
    private final ClipboardHistoryEntry entry;

    public ClipboardCaptureResult(ClipboardCaptureStatus status, String message,
                                  ClipboardHistoryEntry entry) {
        if (status == null) throw new IllegalArgumentException("Status must not be null.");
        this.status = status;
        this.message = message == null ? "" : message;
        this.entry = entry;
    }

    public ClipboardCaptureStatus getStatus() { return status; }
    public String getMessage() { return message; }
    public ClipboardHistoryEntry getEntry() { return entry; }
    public boolean isCaptured() { return status == ClipboardCaptureStatus.CAPTURED; }
}
