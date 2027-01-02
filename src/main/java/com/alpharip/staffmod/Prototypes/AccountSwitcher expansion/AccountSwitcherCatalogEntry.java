package com.alpharip.staffmod.accountswitchexpansion;

/** Joined live launcher account and optional local metadata. */
public final class AccountSwitcherCatalogEntry {
    private final AccountReference account;
    private final AccountMetadata metadata;
    public AccountSwitcherCatalogEntry(AccountReference account, AccountMetadata metadata) {
        if (account == null) throw new IllegalArgumentException("Account is required.");
        this.account = account;
        this.metadata = metadata == null ? AccountMetadata.empty(account.getKey()) : metadata;
    }
    public AccountReference getAccount() { return account; }
    public AccountMetadata getMetadata() { return metadata; }
    public String getDisplayName() { return metadata.getDisplayLabel(account.getDisplayName()); }
}
