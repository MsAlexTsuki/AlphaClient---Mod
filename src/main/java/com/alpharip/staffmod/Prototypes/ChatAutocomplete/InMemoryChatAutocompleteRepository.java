package com.alpharip.staffmod.chatautocomplete;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Synchronized insertion-ordered repository; duplicate values are retained. */
public final class InMemoryChatAutocompleteRepository
        implements ChatAutocompleteRepository {
    private final List<ChatAutocompleteRecord> records =
        new ArrayList<ChatAutocompleteRecord>();

    @Override
    public synchronized void add(ChatAutocompleteRecord record) {
        if (record == null) {
            throw new IllegalArgumentException("Record must not be null.");
        }
        records.add(record);
    }

    @Override
    public synchronized List<ChatAutocompleteRecord> snapshot() {
        return Collections.unmodifiableList(
            new ArrayList<ChatAutocompleteRecord>(records)
        );
    }

    @Override
    public synchronized void clear() {
        records.clear();
    }
}
