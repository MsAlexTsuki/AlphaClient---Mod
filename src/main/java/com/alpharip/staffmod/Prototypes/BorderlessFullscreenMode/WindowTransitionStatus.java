package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Stable outcomes for a requested window transition. */
public enum WindowTransitionStatus {
    APPLIED,
    DISABLED,
    INVALID_REQUEST,
    DISPLAY_NOT_FOUND,
    MODE_NOT_SUPPORTED,
    EXCLUSIVE_MODE_DISABLED,
    BACKEND_REJECTED,
    BACKEND_ERROR,
    ROLLED_BACK
}
