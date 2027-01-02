package com.alpharip.staffmod.accentcolorpicker;

public final class AccentColorResult {
    private final AccentColorResultCode code;
    private final String message;
    private final int affectedCount;

    public AccentColorResult(AccentColorResultCode code, String message, int affectedCount) {
        this.code = code;
        this.message = message;
        this.affectedCount = affectedCount;
    }

    public AccentColorResultCode getCode() { return code; }
    public String getMessage() { return message; }
    public int getAffectedCount() { return affectedCount; }
}