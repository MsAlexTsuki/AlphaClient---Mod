package com.alpharip.staffmod.chatautocomplete;

import java.util.List;

/** Storage boundary for raw autocomplete records. */
public interface ChatAutocompleteRepository {
    void add(ChatAutocompleteRecord record);
    List<ChatAutocompleteRecord> snapshot();
    void clear();
}
