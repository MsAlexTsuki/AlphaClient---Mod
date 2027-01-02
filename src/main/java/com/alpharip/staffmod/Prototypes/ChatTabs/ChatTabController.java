package com.alpharip.staffmod.chattabs;
import java.util.*;
public final class ChatTabController {
    private final ChatTabService service;
    public ChatTabController(ChatTabService s){
        if(s==null)throw new IllegalArgumentException("service");
        service=s;
    }
    public ChatTabResult create(String id,
    String name,
    int order){
        return service.createTab(id,
        name,
        order);
    }
    public ChatTabResult rename(String id,
    String name){
        return service.renameTab(id,
        name);
    }
    public ChatTabResult remove(String id){
        return service.removeTab(id);
    }
    public ChatTabResult activate(String id){
        return service.activate(id);
    }
    public ChatTabResult addRule(ChatTabRoutingRule r){
        return service.addRule(r);
    }
    public ChatTabResult removeRule(String id){
        return service.removeRule(id);
    }
    public ChatTabResult receive(ChatTabMessage m){
        return service.accept(m);
    }
    public List<ChatTabMessage> messages(String id){
        return service.getMessages(id);
    }
    public List<ChatTabSearchMatch> search(ChatTabSearchQuery q){
        return service.search(q);
    }
    public ChatTabSnapshot snapshot(){
        return service.snapshot();
    }
}
