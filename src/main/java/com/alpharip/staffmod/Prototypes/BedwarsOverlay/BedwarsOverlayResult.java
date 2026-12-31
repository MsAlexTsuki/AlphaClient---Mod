package com.alpharip.staffmod.Prototypes.BedwarsOverlay;
public final class BedwarsOverlayResult {
    private final boolean success;
    private final String code;
    private final BedwarsOverlayValidation validation;
    private final BedwarsOverlaySnapshot snapshot;
    public BedwarsOverlayResult(boolean s, String c, BedwarsOverlayValidation v, BedwarsOverlaySnapshot x) {
        success=s;
        code=c;
        validation=v;
        snapshot=x;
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
