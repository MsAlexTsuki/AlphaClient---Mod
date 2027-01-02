package com.alpharip.staffmod.accountswitchexpansion;

/** Limits and feature switches for the account-organization expansion. */
public final class AccountSwitcherExpansionSettings {
    private final boolean enabled;
    private final int maximumAccounts;
    private final int maximumHistory;
    private final int maximumAliasLength;
    private final int maximumNoteLength;
    private final int maximumTagsPerAccount;
    private final boolean hideHiddenAccountsByDefault;

    public AccountSwitcherExpansionSettings(boolean enabled, int maximumAccounts,
            int maximumHistory, int maximumAliasLength, int maximumNoteLength,
            int maximumTagsPerAccount, boolean hideHiddenAccountsByDefault) {
        this.enabled = enabled;
        this.maximumAccounts = maximumAccounts;
        this.maximumHistory = maximumHistory;
        this.maximumAliasLength = maximumAliasLength;
        this.maximumNoteLength = maximumNoteLength;
        this.maximumTagsPerAccount = maximumTagsPerAccount;
        this.hideHiddenAccountsByDefault = hideHiddenAccountsByDefault;
    }
    public static AccountSwitcherExpansionSettings defaults() {
        return new AccountSwitcherExpansionSettings(true, 50, 200, 40, 240, 8, true);
    }
    public boolean isEnabled() { return enabled; }
    public int getMaximumAccounts() { return maximumAccounts; }
    public int getMaximumHistory() { return maximumHistory; }
    public int getMaximumAliasLength() { return maximumAliasLength; }
    public int getMaximumNoteLength() { return maximumNoteLength; }
    public int getMaximumTagsPerAccount() { return maximumTagsPerAccount; }
    public boolean isHideHiddenAccountsByDefault() { return hideHiddenAccountsByDefault; }
}
