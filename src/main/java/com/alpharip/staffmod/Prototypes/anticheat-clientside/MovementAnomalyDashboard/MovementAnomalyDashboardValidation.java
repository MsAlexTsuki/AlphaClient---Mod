package com.alpharip.staffmod.staffops.ideas;
/** Structured validation outcome. */
public final class MovementAnomalyDashboardValidation {
    private final boolean valid;
    private final String code, message;
    public MovementAnomalyDashboardValidation(boolean v, String c, String m) {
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
    public static MovementAnomalyDashboardValidation accepted() {
        return new MovementAnomalyDashboardValidation(true, "OK", "Input accepted.");
    }
    public static MovementAnomalyDashboardValidation rejected(String c, String m) {
        return new MovementAnomalyDashboardValidation(false, c, m);
    }
}
