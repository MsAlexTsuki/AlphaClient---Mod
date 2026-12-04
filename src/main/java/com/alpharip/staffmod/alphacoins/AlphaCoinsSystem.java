package com.alpharip.staffmod.alphacoins;

import java.util.List;

/** Supabase-backed AlphaCoins payment and wallet entry point. */
public final class AlphaCoinsSystem {
    public static final String PAYMENT_METHOD_ID = "alphacoins";
    public static final String DISPLAY_NAME = "AlphaCoins";

    private final AlphaCoinsAccountService accountService;
    private final AlphaCoinsPaymentService paymentService;

    public AlphaCoinsSystem(AlphaCoinsAccountService accountService) {
        if (accountService == null) throw new IllegalArgumentException("accountService is required");
        this.accountService = accountService;
        this.paymentService = new AlphaCoinsPaymentService(accountService);
    }

    public AlphaCoinsAccountService getAccountService() { return accountService; }
    public AlphaCoinsPaymentService getPaymentService() { return paymentService; }
    public String getPaymentMethodId() { return PAYMENT_METHOD_ID; }
    public String getDisplayName() { return DISPLAY_NAME; }

    public AlphaCoinsWalletSnapshot getWallet() throws Exception { return accountService.getWallet(); }
    public List<AlphaCoinsTransaction> getTransactions(int limit) throws Exception {
        return accountService.getTransactions(limit);
    }
}
