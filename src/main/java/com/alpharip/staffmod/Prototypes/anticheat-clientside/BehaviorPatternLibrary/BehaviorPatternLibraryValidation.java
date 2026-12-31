package com.alpharip.staffmod.staffops.ideas;
/** Structured validation outcome. */
public final class BehaviorPatternLibraryValidation {
    private final boolean valid;
    private final String code, message;
    public BehaviorPatternLibraryValidation(boolean valid, String code, String message) {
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
    public static BehaviorPatternLibraryValidation accepted() {
        return new BehaviorPatternLibraryValidation(true, "OK", "Input accepted.");
    }
    public static BehaviorPatternLibraryValidation rejected(String code, String message) {
        return new BehaviorPatternLibraryValidation(false, code, message);
    }
}
