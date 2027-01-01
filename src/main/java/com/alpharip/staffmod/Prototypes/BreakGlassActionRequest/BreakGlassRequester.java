package com.alpharip.staffmod.prototypes.breakglass;

/** Immutable requester identity supplied by a trusted account adapter. */
public final class BreakGlassRequester {
    private final String accountId;
    private final String displayName;

    public BreakGlassRequester(String accountId, String displayName) {
        this.accountId = requireText(accountId, "accountId");
        this.displayName = requireText(displayName, "displayName");
    }

    public String getAccountId() { return accountId; }
    public String getDisplayName() { return displayName; }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return value.trim();
    }
}
