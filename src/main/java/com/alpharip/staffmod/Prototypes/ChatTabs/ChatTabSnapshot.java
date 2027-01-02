package com.alpharip.staffmod.chattabs;
import java.util.*;
public final class ChatTabSnapshot {
    private final List<ChatTab> tabs;
    private final Map<String,Integer> unread;
    private final String active;
    public ChatTabSnapshot(List<ChatTab> tabs,
    Map<String,
    Integer> unread,
    String active){
        this.tabs=Collections.unmodifiableList(new ArrayList<ChatTab>(tabs));
        this.unread=Collections.unmodifiableMap(new HashMap<String,
        Integer>(unread));
        this.active=active;
    }
    public List<ChatTab> getTabs(){
        return tabs;
    }
    public Map<String,Integer> getUnreadCounts(){
        return unread;
    }
    public String getActiveTabId(){
        return active;
    }
}
