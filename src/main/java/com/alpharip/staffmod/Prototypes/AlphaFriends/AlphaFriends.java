package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Standalone AlphaFriends prototype facade; preserves the original idea API. */
public class AlphaFriends {
    private boolean enabled=true;
    private final List<String> records=new ArrayList<String>();
    private final FriendRegistry registry=new FriendRegistry();
    private final FriendService service=new FriendService(registry,new InMemoryFriendStorage());
    public boolean isEnabled(){return enabled;}
    public void setEnabled(boolean value){enabled=value;}
    public void addRecord(String value){if(value!=null)records.add(value);}
    public List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
    public void clearRecords(){records.clear();}
    public FriendRegistry getRegistry(){return registry;}
    public FriendService getService(){return service;}
}
