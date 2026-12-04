package com.alpharip.staffmod.alphacoins;

/** Result returned to the store checkout flow. */
public final class AlphaCoinsPaymentResult {
    private final AlphaCoinsPaymentStatus status;
    private final String message;
    private final AlphaCoinsPaymentReceipt receipt;

    private AlphaCoinsPaymentResult(AlphaCoinsPaymentStatus status, String message,
                                    AlphaCoinsPaymentReceipt receipt) {
        this.status = status;
        this.message = message;
        this.receipt = receipt;
    }

    public static AlphaCoinsPaymentResult success(AlphaCoinsPaymentReceipt receipt) {
        return new AlphaCoinsPaymentResult(AlphaCoinsPaymentStatus.SUCCESS, "Payment completed.", receipt);
    }

    public static AlphaCoinsPaymentResult failure(AlphaCoinsPaymentStatus status, String message) {
        if (status == null || status == AlphaCoinsPaymentStatus.SUCCESS)
            throw new IllegalArgumentException("A failure status is required");
        return new AlphaCoinsPaymentResult(status, message, null);
    }

    public AlphaCoinsPaymentStatus getStatus() { return status; }
    public String getMessage() { return message; }
    public AlphaCoinsPaymentReceipt getReceipt() { return receipt; }
    public boolean isSuccessful() { return status == AlphaCoinsPaymentStatus.SUCCESS; }
}
