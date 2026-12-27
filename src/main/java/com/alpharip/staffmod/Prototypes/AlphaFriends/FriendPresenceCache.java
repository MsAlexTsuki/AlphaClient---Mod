package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class FriendPresenceCache {
    private final Map<String,FriendPresence> presence=new LinkedHashMap<String,FriendPresence>();
    public synchronized void update(FriendPresence value){if(value!=null)presence.put(value.getPlayerId(),value);}
    public synchronized FriendPresence get(String id){FriendPresence p=presence.get(id);return p==null?new FriendPresence(id,FriendStatus.UNKNOWN,"",0L):p;}
    public synchronized Map<String,FriendPresence> snapshot(){return Collections.unmodifiableMap(new LinkedHashMap<String,FriendPresence>(presence));}
    public synchronized void clear(){presence.clear();}
}
