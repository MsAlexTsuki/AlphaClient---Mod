package com.alpharip.staffmod.Prototypes.BehaviorClusterer;
/** Result of validating a proposed cluster name and behavior label. */
public final class BehaviorClusterValidation {
    private final boolean valid;
    private final String code;
    private final String message;
    private BehaviorClusterValidation(boolean valid, String code, String message) {
        this.valid=valid;
        this.code=code;
        this.message=message;
    }
    public static BehaviorClusterValidation valid() {
        return new BehaviorClusterValidation(true, "OK", "Input is valid.");
    }
    public static BehaviorClusterValidation invalid(String code, String message) {
        return new BehaviorClusterValidation(false, code, message);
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
}
