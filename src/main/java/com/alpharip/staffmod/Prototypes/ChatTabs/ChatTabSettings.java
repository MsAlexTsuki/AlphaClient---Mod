package com.alpharip.staffmod.chattabs;
public final class ChatTabSettings {
    private final int maxTabs,maxName,maxMessage,capacity;
    private final boolean enabled,multiple;
    public ChatTabSettings(int tabs,
    int name,
    int message,
    int capacity,
    boolean enabled,
    boolean multiple){
        if(tabs<1||name<1||message<1||capacity<1)throw new IllegalArgumentException("Limits must be positive");
        maxTabs=tabs;
        maxName=name;
        maxMessage=message;
        this.capacity=capacity;
        this.enabled=enabled;
        this.multiple=multiple;
    }
    public static ChatTabSettings defaults(){
        return new ChatTabSettings(32,
        32,
        12000,
        1000,
        true,
        false);
    }
    public int getMaxTabs(){
        return maxTabs;
    }
    public int getMaxNameLength(){
        return maxName;
    }
    public int getMaxMessageLength(){
        return maxMessage;
    }
    public int getDefaultCapacity(){
        return capacity;
    }
    public boolean isEnabled(){
        return enabled;
    }
    public boolean isAllowMultipleRoutes(){
        return multiple;
    }
}
