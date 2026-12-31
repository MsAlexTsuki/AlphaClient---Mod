package com.alpharip.staffmod.Prototypes.BedwarsOverlay;

/** Result of a validated BedWars overlay state operation. */
public final class BedwarsOverlayResult {
    private final boolean success;
    private final String code;
    private final BedwarsOverlayValidation validation;
    private final BedwarsOverlaySnapshot snapshot;

    public BedwarsOverlayResult(
            boolean success,
            String code,
            BedwarsOverlayValidation validation,
            BedwarsOverlaySnapshot snapshot) {
        if (code == null || validation == null || snapshot == null) {
            throw new IllegalArgumentException("Result code, validation and snapshot are required.");
        }
        this.success = success;
        this.code = code;
        this.validation = validation;
        this.snapshot = snapshot;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getCode() {
        return code;
    }

    public BedwarsOverlayValidation getValidation() {
        return validation;
    }

    public BedwarsOverlaySnapshot getSnapshot() {
        return snapshot;
    }
}
