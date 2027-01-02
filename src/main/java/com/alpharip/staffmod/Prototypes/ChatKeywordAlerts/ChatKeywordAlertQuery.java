package com.alpharip.staffmod.chatkeywordalerts;

/** Immutable bounded filters for searching generated alert history. */
public final class ChatKeywordAlertQuery {
    private final String text;
    private final String ruleId;
    private final long fromTimestamp;
    private final long toTimestamp;
    private final int limit;
    private final boolean caseSensitive;

    public ChatKeywordAlertQuery(String text, String ruleId, long fromTimestamp,
                                 long toTimestamp, int limit, boolean caseSensitive) {
        if (fromTimestamp < 0L || toTimestamp < fromTimestamp || limit < 1 || limit > 10000)
            throw new IllegalArgumentException("Invalid time range or result limit.");
        this.text = text == null ? "" : text.trim();
        this.ruleId = ruleId == null ? "" : ruleId.trim();
        this.fromTimestamp = fromTimestamp;
        this.toTimestamp = toTimestamp;
        this.limit = limit;
        this.caseSensitive = caseSensitive;
    }

    public String getText() { return text; }
    public String getRuleId() { return ruleId; }
    public long getFromTimestamp() { return fromTimestamp; }
    public long getToTimestamp() { return toTimestamp; }
    public int getLimit() { return limit; }
    public boolean isCaseSensitive() { return caseSensitive; }
}