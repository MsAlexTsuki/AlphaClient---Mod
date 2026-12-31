package com.alpharip.staffmod.staffops.ideas;
/** Structured validation outcome. */
public final class BehaviorSequenceEngineValidation {
    private final boolean valid;
    private final String code, message;
    public BehaviorSequenceEngineValidation(boolean valid, String code, String message) {
        this.valid=valid;
        this.code=code;
        this.message=message;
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
    public static BehaviorSequenceEngineValidation accepted() {
        return new BehaviorSequenceEngineValidation(true, "OK", "Input accepted.");
    }
    public static BehaviorSequenceEngineValidation rejected(String code, String message) {
        return new BehaviorSequenceEngineValidation(false, code, message);
    }
}
