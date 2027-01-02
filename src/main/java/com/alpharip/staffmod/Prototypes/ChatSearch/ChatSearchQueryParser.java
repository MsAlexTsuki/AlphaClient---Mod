package com.alpharip.staffmod.chatsearch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ChatSearchQueryParser {
    public ChatSearchParseResult parse(String source, ChatSearchSettings settings) {
        if (source == null || source.trim().isEmpty()) {
            return ChatSearchParseResult.failure(ChatSearchStatus.EMPTY_QUERY, "Enter a search term.");
        }
        if (settings == null) return ChatSearchParseResult.failure(ChatSearchStatus.INVALID_QUERY, "Settings are required.");
        if (source.length() > settings.getMaxQueryLength()) {
            return ChatSearchParseResult.failure(ChatSearchStatus.INVALID_QUERY, "Query exceeds the configured length limit.");
        }

        List<String> parts = tokenize(source);
        if (parts == null) return ChatSearchParseResult.failure(ChatSearchStatus.INVALID_QUERY, "Unclosed quoted phrase.");
        if (parts.isEmpty() || parts.size() > settings.getMaxTerms()) {
            return ChatSearchParseResult.failure(ChatSearchStatus.INVALID_QUERY, "Query has no terms or exceeds the term limit.");
        }

        List<ChatSearchTerm> terms = new ArrayList<ChatSearchTerm>();
        for (String part : parts) {
            boolean negated = part.startsWith("-") && part.length() > 1;
            String value = negated ? part.substring(1) : part;
            ChatSearchField field = ChatSearchField.ANY;
            int colon = value.indexOf(':');
            if (colon >= 0) {
                String fieldName = value.substring(0, colon).toLowerCase(Locale.ROOT);
                if ("text".equals(fieldName)) field = ChatSearchField.TEXT;
                else if ("sender".equals(fieldName)) field = ChatSearchField.SENDER;
                else if ("channel".equals(fieldName)) field = ChatSearchField.CHANNEL;
                else return ChatSearchParseResult.failure(ChatSearchStatus.INVALID_QUERY, "Unknown field: " + fieldName);
                value = value.substring(colon + 1);
            }
            ChatSearchMatchMode mode = ChatSearchMatchMode.CONTAINS;
            if (value.startsWith("=")) {
                mode = ChatSearchMatchMode.EXACT;
                value = value.substring(1);
            } else if (value.startsWith("^")) {
                mode = ChatSearchMatchMode.PREFIX;
                value = value.substring(1);
            }
            if (value.trim().isEmpty()) return ChatSearchParseResult.failure(ChatSearchStatus.INVALID_QUERY, "A search term is empty.");
            terms.add(new ChatSearchTerm(field, value, mode, negated, settings.isCaseSensitive()));
        }
        return ChatSearchParseResult.success(new ChatSearchQuery(terms, 0L, 0L,
            settings.getMaxResults(), ChatSearchSortOrder.NEWEST));
    }

    private List<String> tokenize(String source) {
        List<String> parts = new ArrayList<String>();
        StringBuilder current = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < source.length(); i++) {
            char c = source.charAt(i);
            if (c == '"') {
                quoted = !quoted;
            } else if (Character.isWhitespace(c) && !quoted) {
                if (current.length() > 0) {
                    parts.add(current.toString());
                    current.setLength(0);
                }
            } else {
                current.append(c);
            }
        }
        if (quoted) return null;
        if (current.length() > 0) parts.add(current.toString());
        return parts;
    }
}