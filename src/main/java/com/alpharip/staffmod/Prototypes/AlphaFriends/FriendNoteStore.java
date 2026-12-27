package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class FriendNoteStore {
    private final Map<String,FriendNote> notes=new LinkedHashMap<String,FriendNote>();
    public synchronized void put(FriendNote note){if(note!=null)notes.put(note.getPlayerId(),note);}
    public synchronized FriendNote get(String playerId){return notes.get(playerId);}
    public synchronized boolean remove(String playerId){return notes.remove(playerId)!=null;}
    public synchronized Map<String,FriendNote> all(){return Collections.unmodifiableMap(new LinkedHashMap<String,FriendNote>(notes));}
}
