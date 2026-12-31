package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.Collection;
public final class FriendService {
 private final FriendRegistry registry; private final FriendStorage storage;
 public FriendService(FriendRegistry registry,FriendStorage storage){if(registry==null||storage==null)throw new IllegalArgumentException("dependencies required");this.registry=registry;this.storage=storage;}
 public boolean add(String id,String username){boolean ok=registry.add(new Friend(id,username,System.currentTimeMillis(),false,null));if(ok)save();return ok;}
 public boolean remove(String id){boolean ok=registry.remove(id);if(ok)save();return ok;}
 public boolean setFavorite(String id,boolean value){Friend f=registry.get(id);if(f==null)return false;boolean ok=registry.update(f.withFavorite(value));if(ok)save();return ok;}
 public boolean rename(String id,String name){Friend f=registry.get(id);if(f==null)return false;boolean ok=registry.update(f.withUsername(name));if(ok)save();return ok;}
 public void load(){Collection<Friend> values=storage.loadFriends();registry.replaceAll(values);}
 public void save(){storage.saveFriends(registry.all());}
 public int count(){return registry.size();}
}
