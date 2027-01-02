package com.alpharip.staffmod.accountswitchexpansion;

import java.util.Locale;

/** Runtime-only identity supplied by the existing Alpha Launcher bridge. */
public final class AccountReference {
    private final String key;
    private final String displayName;
    private final String emailHint;

    public AccountReference(String key, String displayName, String emailHint) {
        if (key == null || key.trim().isEmpty() || displayName == null
                || displayName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account key and display name are required.");
        }
        this.key = key.trim();
        this.displayName = displayName.trim();
        this.emailHint = emailHint == null ? "" : emailHint.trim();
    }

    public String getKey() { return key; }
    public String getDisplayName() { return displayName; }
    public String getEmailHint() { return emailHint; }

    public String getSearchText() {
        return (displayName + " " + emailHint).toLowerCase(Locale.ROOT);
    }
}
