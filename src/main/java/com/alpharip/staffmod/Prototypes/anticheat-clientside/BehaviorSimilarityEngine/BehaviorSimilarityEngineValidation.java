package com.alpharip.staffmod.staffops.ideas;
/** Structured validation outcome. */
public final class BehaviorSimilarityEngineValidation {
    private final boolean valid;
    private final String code, message;
    public BehaviorSimilarityEngineValidation(boolean v, String c, String m) {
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
    public static BehaviorSimilarityEngineValidation accepted() {
        return new BehaviorSimilarityEngineValidation(true, "OK", "Input accepted.");
    }
    public static BehaviorSimilarityEngineValidation rejected(String c, String m) {
        return new BehaviorSimilarityEngineValidation(false, c, m);
    }
}
