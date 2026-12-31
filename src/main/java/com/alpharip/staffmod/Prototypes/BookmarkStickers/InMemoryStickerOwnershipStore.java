package com.alpharip.staffmod.prototypes.bookmarkstickers;

import java.util.*;

public final class InMemoryStickerOwnershipStore implements StickerOwnershipStore {
 private final Map<String,Map<String,StickerOwnership>> owned=new HashMap<String,Map<String,StickerOwnership>>();
 public synchronized boolean owns(String owner,String sticker){Map<String,StickerOwnership> m=owned.get(owner);return m!=null&&m.containsKey(sticker);}
 public synchronized boolean grant(StickerOwnership o){if(o==null)throw new IllegalArgumentException("ownership required");Map<String,StickerOwnership> m=owned.get(o.getOwnerId());if(m==null){m=new LinkedHashMap<String,StickerOwnership>();owned.put(o.getOwnerId(),m);}if(m.containsKey(o.getStickerId()))return false;m.put(o.getStickerId(),o);return true;}
 public synchronized boolean revoke(String owner,String sticker){Map<String,StickerOwnership> m=owned.get(owner);return m!=null&&m.remove(sticker)!=null;}
 public synchronized Set<String> stickersFor(String owner){Map<String,StickerOwnership> m=owned.get(owner);return Collections.unmodifiableSet(m==null?new LinkedHashSet<String>():new LinkedHashSet<String>(m.keySet()));}
}