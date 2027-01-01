package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

/** Immutable service result with optional validation details. */
public final class CalibrationSessionResult {
    private final boolean success;
    private final String message;
    private final CalibrationSession session;
    private final CalibrationSessionValidation validation;
    private CalibrationSessionResult(boolean success, String message, CalibrationSession session, CalibrationSessionValidation validation) {
        this.success = success; this.message = message; this.session = session; this.validation = validation;
    }
    public static CalibrationSessionResult success(String message, CalibrationSession session) { return new CalibrationSessionResult(true, message, session, null); }
    public static CalibrationSessionResult failure(String message) { return new CalibrationSessionResult(false, message, null, null); }
    public static CalibrationSessionResult invalid(CalibrationSessionValidation validation) { return new CalibrationSessionResult(false, "Validation failed.", null, validation); }
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public CalibrationSession getSession() { return session; }
    public CalibrationSessionValidation getValidation() { return validation; }
}