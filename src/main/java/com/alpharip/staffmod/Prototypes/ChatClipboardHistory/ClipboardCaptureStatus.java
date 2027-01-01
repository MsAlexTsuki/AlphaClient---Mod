package com.alpharip.staffmod.chatclipboardhistory;

/** Stable outcomes returned by a clipboard-history capture operation. */
public enum ClipboardCaptureStatus {
    CAPTURED,
    DISABLED,
    EMPTY_INPUT,
    INVALID_INPUT,
    DUPLICATE,
    ENTRY_TOO_LARGE,
    STORAGE_REJECTED
}
