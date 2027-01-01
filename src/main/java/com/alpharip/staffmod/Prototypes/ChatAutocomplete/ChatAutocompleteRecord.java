package com.alpharip.staffmod.chatautocomplete;

/** Immutable raw completion candidate. Values are preserved exactly as entered. */
public final class ChatAutocompleteRecord {
    private final String id;
    private final String value;
    private final long createdAtMillis;
    private final long insertionOrder;

    public ChatAutocompleteRecord(String id, String value, long createdAtMillis,
                                  long insertionOrder) {
        if (id == null || id.trim().isEmpty() || value == null
                || createdAtMillis < 0L || insertionOrder < 0L) {
            throw new IllegalArgumentException("Invalid autocomplete record.");
        }
        this.id = id;
        this.value = value;
        this.createdAtMillis = createdAtMillis;
        this.insertionOrder = insertionOrder;
    }

    public String getId() { return id; }
    public String getValue() { return value; }
    public long getCreatedAtMillis() { return createdAtMillis; }
    public long getInsertionOrder() { return insertionOrder; }
}
