package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
public final class InMemoryFriendStorage implements FriendStorage {
    private final List<Friend> friends=new ArrayList<Friend>();
    public synchronized Collection<Friend> loadFriends(){return Collections.unmodifiableList(new ArrayList<Friend>(friends));}
    public synchronized void saveFriends(Collection<Friend> values){friends.clear();if(values!=null)friends.addAll(values);}
}
