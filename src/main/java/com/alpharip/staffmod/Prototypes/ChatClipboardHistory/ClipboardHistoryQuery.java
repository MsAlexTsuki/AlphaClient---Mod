package com.alpharip.staffmod.chatclipboardhistory;

/** Search criteria for stored clipboard entries. */
public final class ClipboardHistoryQuery {
    private final String text;
    private final boolean caseSensitive;
    private final boolean searchSourceLabels;
    private final int maximumResults;

    public ClipboardHistoryQuery(String text, boolean caseSensitive,
            boolean searchSourceLabels, int maximumResults) {
        this.text = text == null ? "" : text;
        this.caseSensitive = caseSensitive;
        this.searchSourceLabels = searchSourceLabels;
        this.maximumResults = maximumResults;
    }

    public static ClipboardHistoryQuery text(String text, int maximumResults) {
        return new ClipboardHistoryQuery(text, false, false, maximumResults);
    }

    public String getText() { return text; }
    public boolean isCaseSensitive() { return caseSensitive; }
    public boolean isSearchSourceLabels() { return searchSourceLabels; }
    public int getMaximumResults() { return maximumResults; }
}
