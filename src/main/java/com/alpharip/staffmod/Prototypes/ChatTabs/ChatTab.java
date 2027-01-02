package com.alpharip.staffmod.chattabs;
public final class ChatTab {
    private final String id,name;
    private final int order,capacity;
    private final boolean enabled,retainUnread;
    public ChatTab(String id,
    String name,
    int order,
    int capacity,
    boolean enabled,
    boolean retainUnread){
        if(blank(id)||blank(name)||capacity<1)throw new IllegalArgumentException("Invalid tab");
        this.id=id.trim();
        this.name=name.trim();
        this.order=order;
        this.capacity=capacity;
        this.enabled=enabled;
        this.retainUnread=retainUnread;
    }
    private static boolean blank(String s){
        return s==null||s.trim().isEmpty();
    }
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getOrder(){
        return order;
    }
    public int getCapacity(){
        return capacity;
    }
    public boolean isEnabled(){
        return enabled;
    }
    public boolean isRetainUnread(){
        return retainUnread;
    }
    public ChatTab withName(String v){
        return new ChatTab(id,
        v,
        order,
        capacity,
        enabled,
        retainUnread);
    }
    public ChatTab withOrder(int v){
        return new ChatTab(id,
        name,
        v,
        capacity,
        enabled,
        retainUnread);
    }
    public ChatTab withEnabled(boolean v){
        return new ChatTab(id,
        name,
        order,
        capacity,
        v,
        retainUnread);
    }
}
