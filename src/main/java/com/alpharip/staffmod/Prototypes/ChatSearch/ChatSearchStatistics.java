package com.alpharip.staffmod.chatsearch;

public final class ChatSearchStatistics {
    private final int indexedEntries;
    private final int returnedMatches;
    private final int totalMatches;
    private final long elapsedMillis;

    public ChatSearchStatistics(int indexedEntries, int returnedMatches, int totalMatches, long elapsedMillis) {
        this.indexedEntries = indexedEntries;
        this.returnedMatches = returnedMatches;
        this.totalMatches = totalMatches;
        this.elapsedMillis = elapsedMillis;
    }

    public int getIndexedEntries() { return indexedEntries; }
    public int getReturnedMatches() { return returnedMatches; }
    public int getTotalMatches() { return totalMatches; }
    public long getElapsedMillis() { return elapsedMillis; }
}