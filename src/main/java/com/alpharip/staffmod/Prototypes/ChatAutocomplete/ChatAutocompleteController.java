package com.alpharip.staffmod.chatautocomplete;

/** Coordinates suggestion navigation without performing chat insertion. */
public final class ChatAutocompleteController {
    private ChatAutocompleteSession session;

    public synchronized void open(ChatAutocompleteResult result) {
        if (result == null) {
            throw new IllegalArgumentException("Result must not be null.");
        }
        session = new ChatAutocompleteSession(result.getSuggestions());
    }

    public synchronized int moveUp() {
        return session == null ? -1 : session.move(-1);
    }

    public synchronized int moveDown() {
        return session == null ? -1 : session.move(1);
    }

    public synchronized ChatAutocompleteSelection select() {
        return session == null ? null : session.select();
    }

    public synchronized void close() {
        session = null;
    }

    public synchronized boolean isOpen() {
        return session != null;
    }

    public synchronized int getSelectedIndex() {
        return session == null ? -1 : session.getSelectedIndex();
    }
}
