package com.alpharip.staffmod.prototypes.budget;

/** Field-level validation failure. */
public final class BudgetValidationIssue {
    private final String field;
    private final String message;

    public BudgetValidationIssue(String field, String message) {
        this.field = field;
        this.message = message;
    }

    public String getField() { return field; }
    public String getMessage() { return message; }
}
