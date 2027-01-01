package com.alpharip.staffmod.prototypes.breakglass;

/** Request lifecycle. APPROVED records a review outcome and never grants access. */
public enum BreakGlassStatus {
    PENDING, APPROVED, REJECTED, CANCELLED
}
