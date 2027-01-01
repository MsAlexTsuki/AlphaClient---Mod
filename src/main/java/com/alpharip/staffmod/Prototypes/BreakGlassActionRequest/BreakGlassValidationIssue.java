package com.alpharip.staffmod.prototypes.breakglass;

/** One field-specific validation message. */
public final class BreakGlassValidationIssue {
    private final String field;
    private final String message;

    public BreakGlassValidationIssue(String field, String message) {
        this.field = field;
        this.message = message;
    }

    public String getField() { return field; }
    public String getMessage() { return message; }
}
