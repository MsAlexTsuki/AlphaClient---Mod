package com.alpharip.staffmod.staffops.ideas;
/** Structured validation outcome. */
public final class PacketAnomalyDashboardValidation {
    private final boolean valid;
    private final String code, message;
    public PacketAnomalyDashboardValidation(boolean v, String c, String m) {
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
    public static PacketAnomalyDashboardValidation accepted() {
        return new PacketAnomalyDashboardValidation(true, "OK", "Input accepted.");
    }
    public static PacketAnomalyDashboardValidation rejected(String c, String m) {
        return new PacketAnomalyDashboardValidation(false, c, m);
    }
}
