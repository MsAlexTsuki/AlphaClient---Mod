package com.alpharip.staffmod.accountswitchexpansion;

import java.util.List;

public interface AccountActivityRepository {
    void append(AccountActivityEvent event, int maximumEntries);
    List<AccountActivityEvent> getAll();
    void clear();
}
