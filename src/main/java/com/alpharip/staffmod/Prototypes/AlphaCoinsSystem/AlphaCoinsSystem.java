package com.alpharip.staffmod.alphacoins;

import java.util.Objects;

/**
 * Entry point for the standalone AlphaCoins payment-method prototype.
 * This prototype processes purchases against an injected balance provider.
 * It does not implement account transfers, remote persistence, or store integration.
 */
public final class AlphaCoinsSystem {
    public static final String PAYMENT_METHOD_ID = "alphacoins";
    public static final String DISPLAY_NAME = "AlphaCoins";

    private final AlphaCoinsPaymentService paymentService;

    public AlphaCoinsSystem(AlphaCoinsBalanceProvider balanceProvider) {
        this.paymentService = new AlphaCoinsPaymentService(
                Objects.requireNonNull(balanceProvider, "balanceProvider"));
    }

    public AlphaCoinsPaymentService getPaymentService() {
        return paymentService;
    }

    public String getPaymentMethodId() {
        return PAYMENT_METHOD_ID;
    }

    public String getDisplayName() {
        return DISPLAY_NAME;
    }
}
