package com.alpharip.staffmod.staffops.ideas;
/** Structured validation outcome. */
public final class TargetAcquisitionAnalyzerValidation {
    private final boolean valid;
    private final String code, message;
    public TargetAcquisitionAnalyzerValidation(boolean v, String c, String m) {
        valid=v;
        code=c;
        message=m;
    }
    public boolean isValid() {
        return valid;
    }
    public String getCode() {
        return code;
    }
    public String getMessage() {
        return message;
    }
    public static TargetAcquisitionAnalyzerValidation accepted() {
        return new TargetAcquisitionAnalyzerValidation(true, "OK", "Input accepted.");
    }
    public static TargetAcquisitionAnalyzerValidation rejected(String c, String m) {
        return new TargetAcquisitionAnalyzerValidation(false, c, m);
    }
}
