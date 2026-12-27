package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class FriendManagerModel {
 private final FriendRegistry registry; private final FriendPresenceCache presence;
 public FriendManagerModel(FriendRegistry registry,FriendPresenceCache presence){if(registry==null||presence==null)throw new IllegalArgumentException("dependencies required");this.registry=registry;this.presence=presence;}
 public FriendListSnapshot snapshot(){List<Friend> list=new ArrayList<Friend>(registry.all());Collections.sort(list,new java.util.Comparator<Friend>(){public int compare(Friend a,Friend b){if(a.isFavorite()!=b.isFavorite())return a.isFavorite()?-1:1;return a.getUsername().compareToIgnoreCase(b.getUsername());}});return new FriendListSnapshot(list,System.currentTimeMillis());}
 public FriendStatus status(String id){return presence.get(id).getStatus();}
}
