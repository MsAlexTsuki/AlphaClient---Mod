package com.alpharip.staffmod.Prototypes.BestMomentMarker;
public final class MomentMarkerIssue {
    private final String code, message;
    public MomentMarkerIssue(String code, String message) {
        this.code=code;
        this.message=message;
    }
    public String getCode() {
        return code;
    }
    public String getMessage() {
        return message;
    }
}
