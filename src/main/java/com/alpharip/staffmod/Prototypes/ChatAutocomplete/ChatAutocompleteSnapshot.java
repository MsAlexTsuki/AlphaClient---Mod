package com.alpharip.staffmod.chatautocomplete;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable state projection for a future autocomplete panel. */
public final class ChatAutocompleteSnapshot {
    private final boolean enabled;
    private final int recordCount;
    private final List<ChatAutocompleteSuggestion> suggestions;
    private final int selectedIndex;

    public ChatAutocompleteSnapshot(boolean enabled, int recordCount,
                                    List<ChatAutocompleteSuggestion> suggestions,
                                    int selectedIndex) {
        if (recordCount < 0 || suggestions == null
                || selectedIndex < -1 || selectedIndex >= suggestions.size()) {
            throw new IllegalArgumentException("Invalid autocomplete snapshot.");
        }
        this.enabled = enabled;
        this.recordCount = recordCount;
        this.suggestions = Collections.unmodifiableList(
            new ArrayList<ChatAutocompleteSuggestion>(suggestions)
        );
        this.selectedIndex = selectedIndex;
    }

    public boolean isEnabled() { return enabled; }
    public int getRecordCount() { return recordCount; }
    public List<ChatAutocompleteSuggestion> getSuggestions() { return suggestions; }
    public int getSelectedIndex() { return selectedIndex; }
}
