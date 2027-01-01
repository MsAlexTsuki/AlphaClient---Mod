package com.alpharip.staffmod.chatautocomplete;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable response containing suggestions and a diagnostic result code. */
public final class ChatAutocompleteResult {
    private final ChatAutocompleteResultCode code;
    private final String message;
    private final List<ChatAutocompleteSuggestion> suggestions;

    public ChatAutocompleteResult(ChatAutocompleteResultCode code, String message,
                                  List<ChatAutocompleteSuggestion> suggestions) {
        if (code == null || message == null || suggestions == null) {
            throw new IllegalArgumentException("Result fields must not be null.");
        }
        this.code = code;
        this.message = message;
        this.suggestions = Collections.unmodifiableList(
            new ArrayList<ChatAutocompleteSuggestion>(suggestions)
        );
    }

    public ChatAutocompleteResultCode getCode() { return code; }
    public String getMessage() { return message; }
    public List<ChatAutocompleteSuggestion> getSuggestions() { return suggestions; }
    public boolean hasSuggestions() { return !suggestions.isEmpty(); }
}
