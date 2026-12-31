package com.alpharip.staffmod.alphacoins;

import java.util.Objects;

/**
 * Entry point for the standalone AlphaCoins payment-method prototype.
 * This prototype processes purchases and exposes its balance boundary for
 * separately registered reward handlers. It does not provide remote persistence.
 */
public final class AlphaCoinsSystem {
    public static final String PAYMENT_METHOD_ID = "alphacoins";
    public static final String DISPLAY_NAME = "AlphaCoins";

    private final AlphaCoinsBalanceProvider balanceProvider;
    private final AlphaCoinsPaymentService paymentService;

    public AlphaCoinsSystem(AlphaCoinsBalanceProvider balanceProvider) {
        this.balanceProvider = Objects.requireNonNull(balanceProvider, "balanceProvider");
        this.paymentService = new AlphaCoinsPaymentService(this.balanceProvider);
    }

    public AlphaCoinsPaymentService getPaymentService() {
        return paymentService;
    }

    public AlphaCoinsBalanceProvider getBalanceProvider() {
        return balanceProvider;
    }

    public String getPaymentMethodId() {
        return PAYMENT_METHOD_ID;
    }

    public String getDisplayName() {
        return DISPLAY_NAME;
    }
}
