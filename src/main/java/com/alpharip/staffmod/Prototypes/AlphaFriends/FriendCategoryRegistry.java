package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class FriendCategoryRegistry {
    private final Map<String,FriendCategory> categories=new LinkedHashMap<String,FriendCategory>();
    private final Map<String,String> assignments=new LinkedHashMap<String,String>();
    public synchronized void add(FriendCategory c){if(c==null)throw new IllegalArgumentException("category required");categories.put(c.getId(),c);}
    public synchronized Collection<FriendCategory> all(){return Collections.unmodifiableList(new ArrayList<FriendCategory>(categories.values()));}
    public synchronized boolean assign(String playerId,String categoryId){if(!categories.containsKey(categoryId))return false;assignments.put(FriendValidator.requireId(playerId),categoryId);return true;}
    public synchronized String getCategoryId(String playerId){return assignments.get(playerId);}
    public synchronized void unassign(String playerId){assignments.remove(playerId);}
}
