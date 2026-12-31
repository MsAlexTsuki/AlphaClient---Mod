package com.alpharip.staffmod.Prototypes.BestMomentMarker;
public final class MomentMarkerResult {
    private final boolean success;
    private final String code;
    private final MomentMarkerValidation validation;
    private final MomentMarkerSnapshot snapshot;
    public MomentMarkerResult(boolean ok, String code, MomentMarkerValidation validation, MomentMarkerSnapshot snapshot) {
        success=ok;
        this.code=code;
        this.validation=validation;
        this.snapshot=snapshot;
    }
    public boolean isSuccess() {
        return success;
    }
    public String getCode() {
        return code;
    }
    public MomentMarkerValidation getValidation() {
        return validation;
    }
    public MomentMarkerSnapshot getSnapshot() {
        return snapshot;
    }
}
