package com.alpharip.staffmod.staffops.ideas;
/** Structured validation outcome. */
public final class TimerPatternAnalyzerValidation {
    private final boolean valid;
    private final String code, message;
    public TimerPatternAnalyzerValidation(boolean v, String c, String m) {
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
    public static TimerPatternAnalyzerValidation accepted() {
        return new TimerPatternAnalyzerValidation(true, "OK", "Input accepted.");
    }
    public static TimerPatternAnalyzerValidation rejected(String c, String m) {
        return new TimerPatternAnalyzerValidation(false, c, m);
    }
}
