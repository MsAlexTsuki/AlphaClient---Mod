package com.alpharip.staffmod.chatautocomplete;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** UI-neutral state for one suggestion list and its highlighted index. */
public final class ChatAutocompleteSession {
    private final List<ChatAutocompleteSuggestion> suggestions;
    private int selectedIndex;

    public ChatAutocompleteSession(List<ChatAutocompleteSuggestion> suggestions) {
        if (suggestions == null) {
            throw new IllegalArgumentException("Suggestions must not be null.");
        }
        this.suggestions = Collections.unmodifiableList(
            new ArrayList<ChatAutocompleteSuggestion>(suggestions)
        );
        this.selectedIndex = suggestions.isEmpty() ? -1 : 0;
    }

    public synchronized int move(int direction) {
        if (suggestions.isEmpty() || direction == 0) {
            return selectedIndex;
        }
        int size = suggestions.size();
        int next = selectedIndex + (direction > 0 ? 1 : -1);
        if (next < 0) {
            next = size - 1;
        } else if (next >= size) {
            next = 0;
        }
        selectedIndex = next;
        return selectedIndex;
    }

    public synchronized ChatAutocompleteSelection select() {
        if (selectedIndex < 0 || selectedIndex >= suggestions.size()) {
            return null;
        }
        ChatAutocompleteSuggestion suggestion = suggestions.get(selectedIndex);
        return new ChatAutocompleteSelection(
            suggestion.getRecordId(), suggestion.getValue()
        );
    }

    public synchronized int getSelectedIndex() { return selectedIndex; }
    public List<ChatAutocompleteSuggestion> getSuggestions() { return suggestions; }
}
