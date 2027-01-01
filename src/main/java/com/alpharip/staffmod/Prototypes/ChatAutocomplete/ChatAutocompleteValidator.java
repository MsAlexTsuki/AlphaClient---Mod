package com.alpharip.staffmod.chatautocomplete;

/** Validates records and query boundaries before matching. */
public final class ChatAutocompleteValidator {
    public boolean isValidRecord(String value) {
        return value != null;
    }

    public boolean isValidQuery(ChatAutocompleteQuery query) {
        return query != null;
    }

    public boolean isValidSettings(ChatAutocompleteSettings settings) {
        return settings != null;
    }
}
