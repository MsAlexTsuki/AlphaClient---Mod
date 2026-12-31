package com.alpharip.staffmod.Prototypes.BedwarsOverlay;
public final class BedwarsOverlayIssue {
    private final String code, message;
    public BedwarsOverlayIssue(String c, String m) {
        code=c;
        message=m;
    }
    public String getCode() {
        return code;
    }
    public String getMessage() {
        return message;
    }
}
