package com.alpharip.staffmod.prototypes.breakglass;

/** Structured outcome for request, review and cancellation operations. */
public final class BreakGlassOperationResult {
    private final boolean successful;
    private final String code;
    private final String message;
    private final BreakGlassRequestRecord request;

    public BreakGlassOperationResult(boolean successful, String code, String message,
                                     BreakGlassRequestRecord request) {
        this.successful = successful;
        this.code = code;
        this.message = message;
        this.request = request;
    }

    public boolean isSuccessful() { return successful; }
    public String getCode() { return code; }
    public String getMessage() { return message; }
    public BreakGlassRequestRecord getRequest() { return request; }
}
