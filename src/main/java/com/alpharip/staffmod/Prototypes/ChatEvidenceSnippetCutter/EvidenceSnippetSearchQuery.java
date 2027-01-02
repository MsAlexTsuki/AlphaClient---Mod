package com.alpharip.staffmod.chatevidencesnippetcutter;

/** Immutable transcript search criteria with a bounded result count. */
public final class EvidenceSnippetSearchQuery {
    private final String text;
    private final boolean caseSensitive;
    private final boolean searchSourceLabels;
    private final int maximumResults;

    public EvidenceSnippetSearchQuery(String text, boolean caseSensitive,
            boolean searchSourceLabels, int maximumResults) {
        this.text = text == null ? "" : text;
        this.caseSensitive = caseSensitive;
        this.searchSourceLabels = searchSourceLabels;
        this.maximumResults = maximumResults;
    }

    public String getText() { return text; }
    public boolean isCaseSensitive() { return caseSensitive; }
    public boolean isSearchSourceLabels() { return searchSourceLabels; }
    public int getMaximumResults() { return maximumResults; }
}
