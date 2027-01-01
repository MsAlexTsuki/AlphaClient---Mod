package com.alpharip.staffmod.cpstestwithhistory;

/** Immutable validation outcome with a readable diagnostic. */
public final class CpsTestValidation {
    private final boolean valid;
    private final CpsTestResultCode code;
    private final String message;

    public CpsTestValidation(boolean valid, CpsTestResultCode code,
                             String message) {
        if (code == null || message == null) {
            throw new IllegalArgumentException("Validation fields must not be null.");
        }
        this.valid = valid;
        this.code = code;
        this.message = message;
    }

    public boolean isValid() {
        return valid;
    }

    public CpsTestResultCode getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
