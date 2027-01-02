package com.alpharip.staffmod.chatsearch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ChatSearchMatcher {
    public ChatSearchMatch match(ChatSearchEntry entry, ChatSearchQuery query) {
        if (entry == null || query == null) return null;
        List<ChatSearchHighlight> highlights = new ArrayList<ChatSearchHighlight>();
        int score = 0;
        for (ChatSearchTerm term : query.getTerms()) {
            Match found = find(entry, term);
            if (term.isNegated()) {
                if (found != null) return null;
                continue;
            }
            if (found == null) return null;
            score += found.score;
            if (found.highlight != null) highlights.add(found.highlight);
        }
        if (query.getAfterInclusive() > 0L && entry.getTimestamp() < query.getAfterInclusive()) return null;
        if (query.getBeforeInclusive() > 0L && entry.getTimestamp() > query.getBeforeInclusive()) return null;
        return new ChatSearchMatch(entry, score, highlights);
    }

    private Match find(ChatSearchEntry entry, ChatSearchTerm term) {
        Match best = null;
        if (term.getField() == ChatSearchField.ANY || term.getField() == ChatSearchField.TEXT) {
            best = matchText(entry.getText(), term, 3, ChatSearchField.TEXT);
        }
        if (term.getField() == ChatSearchField.ANY || term.getField() == ChatSearchField.SENDER) {
            Match candidate = matchText(entry.getSender(), term, 2, ChatSearchField.SENDER);
            if (candidate != null && (best == null || candidate.score > best.score)) best = candidate;
        }
        if (term.getField() == ChatSearchField.ANY || term.getField() == ChatSearchField.CHANNEL) {
            Match candidate = matchText(entry.getChannel(), term, 1, ChatSearchField.CHANNEL);
            if (candidate != null && (best == null || candidate.score > best.score)) best = candidate;
        }
        return best;
    }

    private Match matchText(String source, ChatSearchTerm term, int weight, ChatSearchField field) {
        String left = term.isCaseSensitive() ? source : source.toLowerCase(Locale.ROOT);
        String right = term.isCaseSensitive() ? term.getValue() : term.getValue().toLowerCase(Locale.ROOT);
        int index;
        if (term.getMode() == ChatSearchMatchMode.EXACT) {
            if (!left.equals(right)) return null;
            index = 0;
        } else if (term.getMode() == ChatSearchMatchMode.PREFIX) {
            if (!left.startsWith(right)) return null;
            index = 0;
        } else {
            index = left.indexOf(right);
            if (index < 0) return null;
        }
        ChatSearchHighlight highlight = source.length() == 0 ? null
            : new ChatSearchHighlight(field, index, Math.min(source.length(), index + right.length()));
        return new Match(weight + (term.getMode() == ChatSearchMatchMode.EXACT ? 2 : 0), highlight);
    }

    private static final class Match {
        private final int score;
        private final ChatSearchHighlight highlight;

        private Match(int score, ChatSearchHighlight highlight) {
            this.score = score;
            this.highlight = highlight;
        }
    }
}