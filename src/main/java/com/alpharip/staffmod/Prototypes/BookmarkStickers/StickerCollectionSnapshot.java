package com.alpharip.staffmod.prototypes.bookmarkstickers;
import java.util.*;
public final class StickerCollectionSnapshot {
 private final String ownerId;private final Set<String> owned,assigned;private final int catalogSize;
 public StickerCollectionSnapshot(String owner,Set<String> owned,Set<String> assigned,int catalogSize){
  if(owner==null||owner.trim().isEmpty()||owned==null||assigned==null||catalogSize<0)throw new IllegalArgumentException("invalid collection");
  ownerId=owner;this.owned=Collections.unmodifiableSet(new LinkedHashSet<String>(owned));this.assigned=Collections.unmodifiableSet(new LinkedHashSet<String>(assigned));this.catalogSize=catalogSize;
 }
 public String getOwnerId(){return ownerId;}public Set<String> getOwned(){return owned;}public Set<String> getAssigned(){return assigned;}
 public int getCatalogSize(){return catalogSize;}public int getUnownedCount(){return Math.max(0,catalogSize-owned.size());}
}