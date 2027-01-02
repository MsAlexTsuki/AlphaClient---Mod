package com.alpharip.staffmod.accountswitchexpansion;

import java.util.List;

/** Storage boundary for account labels and preferences, never authentication data. */
public interface AccountMetadataRepository {
    AccountMetadata get(String accountKey);
    void put(AccountMetadata metadata);
    boolean remove(String accountKey);
    List<AccountMetadata> getAll();
    int size();
}
