package com.alpharip.staffmod.chattabs;
public final class ChatTabSearchQuery {
    private final String text,tab;
    private final boolean cs;
    private final int limit;
    public ChatTabSearchQuery(String text,
    String tab,
    boolean cs,
    int limit){
        if(text==null||text.trim().isEmpty()||limit<1)throw new IllegalArgumentException("Invalid query");
        this.text=text;
        this.tab=tab;
        this.cs=cs;
        this.limit=limit;
    }
    public String getText(){
        return text;
    }
    public String getTabId(){
        return tab;
    }
    public boolean isCaseSensitive(){
        return cs;
    }
    public int getLimit(){
        return limit;
    }
}
