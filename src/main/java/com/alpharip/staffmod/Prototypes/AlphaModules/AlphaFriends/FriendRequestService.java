package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public final class FriendRequestService {
    private final Map<String,FriendRequest> pending=new LinkedHashMap<String,FriendRequest>();
    public synchronized boolean receive(FriendRequest request){if(request==null||pending.containsKey(request.getRequestId()))return false;pending.put(request.getRequestId(),request);return true;}
    public synchronized FriendRequest accept(String id){return pending.remove(id);}
    public synchronized boolean decline(String id){return pending.remove(id)!=null;}
    public synchronized List<FriendRequest> pending(){return Collections.unmodifiableList(new ArrayList<FriendRequest>(pending.values()));}
    public synchronized void clear(){pending.clear();}
}
