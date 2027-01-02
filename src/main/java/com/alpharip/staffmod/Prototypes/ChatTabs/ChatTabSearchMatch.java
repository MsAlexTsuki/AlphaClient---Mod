package com.alpharip.staffmod.chattabs;
public final class ChatTabSearchMatch {
    private final String tab;
    private final ChatTabMessage message;
    public ChatTabSearchMatch(String tab,
    ChatTabMessage message){
        this.tab=tab;
        this.message=message;
    }
    public String getTabId(){
        return tab;
    }
    public ChatTabMessage getMessage(){
        return message;
    }
}
