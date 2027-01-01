package com.alpharip.staffmod.chatclipboardhistory;

/** Explicit capture input; the prototype never reads the operating-system clipboard itself. */
public final class ClipboardCaptureRequest {
    private final String text;
    private final String sourceLabel;
    private final long capturedAtMillis;

    public ClipboardCaptureRequest(String text, String sourceLabel, long capturedAtMillis) {
        this.text = text;
        this.sourceLabel = sourceLabel == null ? "" : sourceLabel;
        this.capturedAtMillis = capturedAtMillis;
    }

    public String getText() { return text; }
    public String getSourceLabel() { return sourceLabel; }
    public long getCapturedAtMillis() { return capturedAtMillis; }
}
