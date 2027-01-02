package com.alpharip.staffmod.accountswitchexpansion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AccountSwitcherExpansionSnapshot {
    private final AccountSwitcherExpansionSettings settings;
    private final List<AccountMetadata> metadata;
    private final List<AccountActivityEvent> history;
    public AccountSwitcherExpansionSnapshot(AccountSwitcherExpansionSettings settings,
            List<AccountMetadata> metadata, List<AccountActivityEvent> history) {
        this.settings = settings;
        this.metadata = Collections.unmodifiableList(new ArrayList<AccountMetadata>(metadata));
        this.history = Collections.unmodifiableList(new ArrayList<AccountActivityEvent>(history));
    }
    public AccountSwitcherExpansionSettings getSettings() { return settings; }
    public List<AccountMetadata> getMetadata() { return metadata; }
    public List<AccountActivityEvent> getHistory() { return history; }
}
