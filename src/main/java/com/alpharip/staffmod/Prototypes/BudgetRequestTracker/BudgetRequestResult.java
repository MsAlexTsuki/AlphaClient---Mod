package com.alpharip.staffmod.prototypes.budget;

/** Operation result with optional request and validation details. */
public final class BudgetRequestResult {
    private final boolean successful;
    private final String message;
    private final BudgetRequest request;
    private final BudgetValidationResult validation;

    public BudgetRequestResult(boolean successful, String message, BudgetRequest request,
                               BudgetValidationResult validation) {
        this.successful = successful;
        this.message = message == null ? "" : message;
        this.request = request;
        this.validation = validation;
    }

    public boolean isSuccessful() { return successful; }
    public String getMessage() { return message; }
    public BudgetRequest getRequest() { return request; }
    public BudgetValidationResult getValidation() { return validation; }
}
