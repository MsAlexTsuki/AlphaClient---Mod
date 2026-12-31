package com.alpharip.staffmod.staffops.ideas;
/** Structured validation outcome. */
public final class ScaffoldPatternDetectorValidation {
    private final boolean valid;
    private final String code, message;
    public ScaffoldPatternDetectorValidation(boolean v, String c, String m) {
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
    public static ScaffoldPatternDetectorValidation accepted() {
        return new ScaffoldPatternDetectorValidation(true, "OK", "Input accepted.");
    }
    public static ScaffoldPatternDetectorValidation rejected(String c, String m) {
        return new ScaffoldPatternDetectorValidation(false, c, m);
    }
}
