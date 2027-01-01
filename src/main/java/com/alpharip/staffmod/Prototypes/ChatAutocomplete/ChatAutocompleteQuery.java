package com.alpharip.staffmod.chatautocomplete;

/** Immutable query supplied by a chat input surface. */
public final class ChatAutocompleteQuery {
    private final String text;
    private final int cursorPosition;

    public ChatAutocompleteQuery(String text, int cursorPosition) {
        if (text == null || cursorPosition < 0 || cursorPosition > text.length()) {
            throw new IllegalArgumentException("Invalid autocomplete query.");
        }
        this.text = text;
        this.cursorPosition = cursorPosition;
    }

    public String getText() { return text; }
    public int getCursorPosition() { return cursorPosition; }

    /** Returns the text before the cursor; completion never rewrites later text. */
    public String getPrefix() {
        return text.substring(0, cursorPosition);
    }
}
