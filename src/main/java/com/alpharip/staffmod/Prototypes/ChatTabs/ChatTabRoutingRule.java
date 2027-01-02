package com.alpharip.staffmod.chattabs;
public final class ChatTabRoutingRule {
    private final String id,tabId,pattern;
    private final ChatTabMatchMode mode;
    private final int priority;
    private final boolean enabled,caseSensitive;
    public ChatTabRoutingRule(String id,
    String tabId,
    String pattern,
    ChatTabMatchMode mode,
    int priority,
    boolean enabled,
    boolean cs){
        if(blank(id)||blank(tabId)||pattern==null||mode==null||(mode!=ChatTabMatchMode.ANY&&pattern.trim().isEmpty()))throw new IllegalArgumentException("Invalid rule");
        this.id=id;
        this.tabId=tabId;
        this.pattern=pattern;
        this.mode=mode;
        this.priority=priority;
        this.enabled=enabled;
        caseSensitive=cs;
    }
    private static boolean blank(String s){
        return s==null||s.trim().isEmpty();
    }
    public String getId(){
        return id;
    }
    public String getTabId(){
        return tabId;
    }
    public String getPattern(){
        return pattern;
    }
    public ChatTabMatchMode getMode(){
        return mode;
    }
    public int getPriority(){
        return priority;
    }
    public boolean isEnabled(){
        return enabled;
    }
    public boolean isCaseSensitive(){
        return caseSensitive;
    }
}
