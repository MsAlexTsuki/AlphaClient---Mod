package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class FriendListSnapshot {
 private final List<Friend> friends; private final long generatedAt;
 public FriendListSnapshot(List<Friend> friends,long generatedAt){this.friends=Collections.unmodifiableList(new ArrayList<Friend>(friends==null?Collections.<Friend>emptyList():friends));this.generatedAt=generatedAt;}
 public List<Friend> getFriends(){return friends;} public long getGeneratedAt(){return generatedAt;}
}
