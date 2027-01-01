package com.alpharip.staffmod.chatautocomplete;

/** Explicitly selected candidate; selection does not send or insert chat text. */
public final class ChatAutocompleteSelection {
    private final String recordId;
    private final String value;

    public ChatAutocompleteSelection(String recordId, String value) {
        if (recordId == null || recordId.trim().isEmpty() || value == null) {
            throw new IllegalArgumentException("Invalid autocomplete selection.");
        }
        this.recordId = recordId;
        this.value = value;
    }

    public String getRecordId() { return recordId; }
    public String getValue() { return value; }
}
