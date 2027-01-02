package com.alpharip.staffmod.accountswitchexpansion;

public final class AccountSwitcherExpansionResult {
    private final AccountSwitcherExpansionResultCode code;
    private final String message;
    private final String accountKey;
    public AccountSwitcherExpansionResult(AccountSwitcherExpansionResultCode code,
            String message, String accountKey) {
        if (code == null) throw new IllegalArgumentException("Result code is required.");
        this.code = code;
        this.message = message == null ? "" : message;
        this.accountKey = accountKey == null ? "" : accountKey;
    }
    public AccountSwitcherExpansionResultCode getCode() { return code; }
    public String getMessage() { return message; }
    public String getAccountKey() { return accountKey; }
    public boolean isSuccessful() {
        return code == AccountSwitcherExpansionResultCode.UPDATED
                || code == AccountSwitcherExpansionResultCode.REMOVED
                || code == AccountSwitcherExpansionResultCode.RECORDED;
    }
}
