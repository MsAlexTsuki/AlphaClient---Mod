package com.alpharip.staffmod.staffops.ideas;
/** Structured validation outcome. */
public final class CombatAnomalyDashboardValidation {
    private final boolean valid;
    private final String code, message;
    public CombatAnomalyDashboardValidation(boolean v, String c, String m) {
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
    public static CombatAnomalyDashboardValidation accepted() {
        return new CombatAnomalyDashboardValidation(true, "OK", "Input accepted.");
    }
    public static CombatAnomalyDashboardValidation rejected(String c, String m) {
        return new CombatAnomalyDashboardValidation(false, c, m);
    }
}
