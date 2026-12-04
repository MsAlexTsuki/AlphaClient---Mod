package com.alpharip.staffmod.alphacoins;

/**
 * Payment facade. All validation and balance changes are ultimately enforced by Supabase;
 * this class contains no local balance, request cache or payment ledger.
 */
public final class AlphaCoinsPaymentService {
    private final AlphaCoinsAccountService accountService;

    public AlphaCoinsPaymentService(AlphaCoinsAccountService accountService) {
        if (accountService == null) throw new IllegalArgumentException("accountService is required");
        this.accountService = accountService;
    }

    public AlphaCoinsPaymentResult pay(AlphaCoinsPaymentRequest request) throws Exception {
        if (request == null || !request.isValid())
            throw new IllegalArgumentException("A request ID, account, item and positive amount are required.");
        String activeAccountId = accountService.getAccountId();
        if (!activeAccountId.equals(request.getAccountId()))
            throw new IllegalStateException("The payment request does not belong to the signed-in Alpha Account.");
        return accountService.spend(request.getItemId(), request.getAmount(),
                request.getRequestId(), "Alpha Store purchase: " + request.getItemId());
    }

    public long getBalance() throws Exception {
        return accountService.getWallet().getBalance();
    }
}
