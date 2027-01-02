package com.alpharip.staffmod.accountswitchexpansion;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized process-local metadata store. */
public final class InMemoryAccountMetadataRepository implements AccountMetadataRepository {
    private final Map<String, AccountMetadata> entries =
            new LinkedHashMap<String, AccountMetadata>();

    public synchronized AccountMetadata get(String key) { return entries.get(key); }
    public synchronized void put(AccountMetadata value) {
        if (value == null) throw new IllegalArgumentException("Metadata is required.");
        entries.put(value.getAccountKey(), value);
    }
    public synchronized boolean remove(String key) { return entries.remove(key) != null; }
    public synchronized List<AccountMetadata> getAll() {
        return new ArrayList<AccountMetadata>(entries.values());
    }
    public synchronized int size() { return entries.size(); }
}
