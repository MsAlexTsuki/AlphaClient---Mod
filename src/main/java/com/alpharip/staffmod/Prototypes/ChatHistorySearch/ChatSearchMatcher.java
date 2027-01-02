package com.alpharip.staffmod.chathistorysearch;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/** Evaluates terms in order and returns highlight offsets only for text-field matches. */
public final class ChatSearchMatcher  {
    public Evaluation evaluate(ChatSearchEntry entry, ChatSearchQuery query)  {
        boolean result = false;
        boolean first = true;
        int score = 0;
        java.util.List<ChatSearchHighlight> highlights = new java.util.ArrayList<ChatSearchHighlight>();
        for (ChatSearchTerm term : query.getTerms())  {
            Hit hit = find(entry, term);
            boolean current = term.isNegated() ? !hit.matched : hit.matched;
            if (first)  {
                result = current;
                first = false;
            }
            else if (term.getJoin() == ChatSearchJoin.OR)  {
                result = result || current;
            }
            else  {
                result = result && current;
            }
            if (hit.matched && !term.isNegated())  {
                score += hit.score;
                if (term.getField() == ChatSearchField.TEXT && hit.start >= 0)  {
                    highlights.add(new ChatSearchHighlight(entry.getId(), hit.start, hit.end));
                }
            }
        }
        return new Evaluation(result, score, highlights);
    }
    private Hit find(ChatSearchEntry entry, ChatSearchTerm term)  {
        if (term.getField() == ChatSearchField.ANY)  {
            Hit text = match(entry.getText(), term);
            if (text.matched) return text;
            Hit sender = match(entry.getSender(), term);
            return sender.matched ? sender : match(entry.getSource(), term);
        }
        String value = term.getField() == ChatSearchField.TEXT ? entry.getText()
        : term.getField() == ChatSearchField.SOURCE ? entry.getSource() : entry.getSender();
        return match(value, term);
    }
    private Hit match(String raw, ChatSearchTerm term)  {
        String value = raw == null ? "" : raw;
        String needle = term.getValue();
        String candidate = value;
        String expected = needle;
        if (!term.isCaseSensitive())  {
            candidate = candidate.toLowerCase(Locale.ROOT);
            expected = expected.toLowerCase(Locale.ROOT);
        }
        if (term.getMode() == ChatSearchMode.REGEX)  {
            int flags = term.isCaseSensitive() ? 0 : Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE;
            Matcher matcher = Pattern.compile(needle, flags).matcher(value);
            return matcher.find() ? new Hit(true, 3, matcher.start(), matcher.end()) : Hit.NONE;
        }
        int start;
        if (term.getMode() == ChatSearchMode.EXACT) start = candidate.equals(expected) ? 0 : -1;
        else if (term.getMode() == ChatSearchMode.PREFIX) start = candidate.startsWith(expected) ? 0 : -1;
        else start = candidate.indexOf(expected);
        if (start < 0) return Hit.NONE;
        int score = term.getMode() == ChatSearchMode.EXACT ? 4 : 2;
        return new Hit(true, score, start, start + expected.length());
    }
    public static final class Evaluation  {
        public final boolean matched;
        public final int score;
        public final java.util.List<ChatSearchHighlight> highlights;
        Evaluation(boolean matched, int score, java.util.List<ChatSearchHighlight> highlights)  {
            this.matched = matched;
            this.score = score;
            this.highlights = highlights;
        }
    }
    private static final class Hit  {
        static final Hit NONE = new Hit(false, 0, -1, -1);
        final boolean matched;
        final int score, start, end;
        Hit(boolean matched, int score, int start, int end)  {
            this.matched = matched;
            this.score = score;
            this.start = start;
            this.end = end;
        }
    }
}
