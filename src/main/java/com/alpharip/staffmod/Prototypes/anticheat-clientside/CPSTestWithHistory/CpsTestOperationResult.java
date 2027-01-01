package com.alpharip.staffmod.cpstestwithhistory;

/** Immutable response from a CPS test lifecycle operation. */
public final class CpsTestOperationResult {
    private final boolean successful;
    private final CpsTestResultCode code;
    private final String message;
    private final CpsTestResult result;

    public CpsTestOperationResult(boolean successful, CpsTestResultCode code,
                                  String message, CpsTestResult result) {
        if (code == null || message == null) {
            throw new IllegalArgumentException("Operation result fields must not be null.");
        }
        this.successful = successful;
        this.code = code;
        this.message = message;
        this.result = result;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public CpsTestResultCode getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public CpsTestResult getResult() {
        return result;
    }
}
