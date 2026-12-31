package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.Collection;
public interface FriendStorage {
    Collection<Friend> loadFriends();
    void saveFriends(Collection<Friend> friends);
}
