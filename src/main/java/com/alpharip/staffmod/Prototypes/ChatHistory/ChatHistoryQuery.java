package com.alpharip.staffmod.chathistory;

/** Immutable bounded transcript-search criteria. */
public final class ChatHistoryQuery {
    private final String text;
    private final String source;
    private final long fromTimestamp;
    private final long toTimestamp;
    private final boolean caseSensitive;
    private final boolean includePinnedOnly;
    private final int maximumResults;

    public ChatHistoryQuery(String text, String source, long fromTimestamp, long toTimestamp,
                            boolean caseSensitive, boolean includePinnedOnly, int maximumResults) {
        this.text = text == null ? "" : text.trim();
        this.source = source == null ? "" : source.trim();
        this.fromTimestamp = fromTimestamp;
        this.toTimestamp = toTimestamp;
        this.caseSensitive = caseSensitive;
        this.includePinnedOnly = includePinnedOnly;
        this.maximumResults = maximumResults;
    }

    public String getText() { return text; }
    public String getSource() { return source; }
    public long getFromTimestamp() { return fromTimestamp; }
    public long getToTimestamp() { return toTimestamp; }
    public boolean isCaseSensitive() { return caseSensitive; }
    public boolean isIncludePinnedOnly() { return includePinnedOnly; }
    public int getMaximumResults() { return maximumResults; }
}