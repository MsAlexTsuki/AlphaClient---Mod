package com.alpharip.staffmod.chathistorysearch;
/** Immutable search limits and enable settings. */
public final class ChatSearchSettings  {
    private final boolean enabled,caseSensitive;
    private final int maxQuery,maxTerms,maxResults,maxSaved;
    public ChatSearchSettings(boolean e,boolean c,int q,int t,int r,int s) {
        enabled=e;
        caseSensitive=c;
        maxQuery=q;
        maxTerms=t;
        maxResults=r;
        maxSaved=s;
    }
    public static ChatSearchSettings defaults() {
        return new ChatSearchSettings(true,false,512,32,500,100);
    }
    public boolean isEnabled() {
        return enabled;
    }
    public boolean isCaseSensitive() {
        return caseSensitive;
    }
    public int getMaxQuery() {
        return maxQuery;
    }
    public int getMaxTerms() {
        return maxTerms;
    }
    public int getMaxResults() {
        return maxResults;
    }
    public int getMaxSaved() {
        return maxSaved;
    }
    public ChatSearchSettings withEnabled(boolean v) {
        return new ChatSearchSettings(v,caseSensitive,maxQuery,maxTerms,maxResults,maxSaved);
    }
}
