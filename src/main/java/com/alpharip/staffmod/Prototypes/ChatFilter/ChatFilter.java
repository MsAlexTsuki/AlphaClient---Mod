package com.alpharip.staffmod.staffops.ideas;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

/**
 * Compatibility facade preserving the original keyword-filter behavior.
 * The expanded rule engine is available through the com.alpharip.staffmod.chatfilter package.
 */
public class ChatFilter {
    private final Set<String> words = new LinkedHashSet<String>();
    private boolean hideNonMatches;

    public synchronized void addKeyword(String value) {
        words.add(requireText(value).toLowerCase(Locale.ROOT));
    }

    public synchronized void removeKeyword(String value) {
        words.remove(requireText(value).toLowerCase(Locale.ROOT));
    }

    public synchronized boolean matches(String line) {
        if (line == null) return false;
        String normalized = line.toLowerCase(Locale.ROOT);
        for (String word : words) {
            if (normalized.contains(word)) return true;
        }
        return false;
    }

    public synchronized boolean shouldDisplay(String line) {
        return !hideNonMatches || matches(line);
    }

    public synchronized void setHideNonMatches(boolean value) {
        hideNonMatches = value;
    }

    public synchronized Set<String> getKeywords() {
        return Collections.unmodifiableSet(new LinkedHashSet<String>(words));
    }

    private static String requireText(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Keyword must not be blank.");
        }
        return value.trim();
    }
}
