package com.alpharip.staffmod.staffops.ideas;
/** Structured validation outcome. */
public final class PlayerBehaviorClusteringValidation {
    private final boolean valid;
    private final String code, message;
    public PlayerBehaviorClusteringValidation(boolean v, String c, String m) {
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
    public static PlayerBehaviorClusteringValidation accepted() {
        return new PlayerBehaviorClusteringValidation(true, "OK", "Input accepted.");
    }
    public static PlayerBehaviorClusteringValidation rejected(String c, String m) {
        return new PlayerBehaviorClusteringValidation(false, c, m);
    }
}
