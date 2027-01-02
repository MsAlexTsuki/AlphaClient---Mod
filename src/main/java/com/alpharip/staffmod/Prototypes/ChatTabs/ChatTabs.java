package com.alpharip.staffmod.staffops.ideas;
import java.util.*;
import com.alpharip.staffmod.chattabs.*;
/** Compatibility facade preserving the original ChatTabs API. */public class ChatTabs {
    private boolean enabled=true;
    private final List<String> records=new ArrayList<String>();
    private final ChatTabService service=new ChatTabService();
    private final ChatTabController controller=new ChatTabController(service);
    public boolean isEnabled(){
        return enabled;
    }
    public void setEnabled(boolean v){
        enabled=v;
    }
    public void addRecord(String s){
        if(s!=null){
            records.add(s);
            if(enabled)service.accept(new ChatTabMessage(records.size(),
            s,
            "",
            "legacy",
            System.currentTimeMillis()));
        }
    }
    public List<String> getRecords(){
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }
    public void clearRecords(){
        records.clear();
    }
    public ChatTabService getService(){
        return service;
    }
    public ChatTabController getController(){
        return controller;
    }
}
