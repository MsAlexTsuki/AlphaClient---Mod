package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class FriendRegistry {
    private final Map<String,Friend> friends=new LinkedHashMap<String,Friend>();
    public synchronized boolean add(Friend friend){if(friend==null||friends.containsKey(friend.getPlayerId()))return false;friends.put(friend.getPlayerId(),friend);return true;}
    public synchronized Friend get(String id){return friends.get(id);}
    public synchronized boolean remove(String id){return friends.remove(id)!=null;}
    public synchronized boolean update(Friend friend){if(friend==null||!friends.containsKey(friend.getPlayerId()))return false;friends.put(friend.getPlayerId(),friend);return true;}
    public synchronized Collection<Friend> all(){return Collections.unmodifiableList(new ArrayList<Friend>(friends.values()));}
    public synchronized int size(){return friends.size();}
    public synchronized void replaceAll(Collection<Friend> values){friends.clear();if(values!=null)for(Friend f:values)if(f!=null)friends.put(f.getPlayerId(),f);}
}
