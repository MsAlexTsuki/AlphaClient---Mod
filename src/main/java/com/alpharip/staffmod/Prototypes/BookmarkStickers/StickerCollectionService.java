package com.alpharip.staffmod.prototypes.bookmarkstickers;
import java.util.*;
public final class StickerCollectionService {
 private final StickerCatalog catalog;private final StickerOwnershipStore ownership;private final BookmarkStickerRepository assignments;
 public StickerCollectionService(StickerCatalog c,StickerOwnershipStore o,BookmarkStickerRepository a){if(c==null||o==null||a==null)throw new IllegalArgumentException("dependencies required");catalog=c;ownership=o;assignments=a;}
 public StickerCollectionSnapshot snapshot(String owner){
  Set<String> owned=ownership.stickersFor(owner),assigned=new LinkedHashSet<String>();
  for(StickerAssignment a:assignments.snapshot().values())if(a.getOwnerId().equals(owner))assigned.add(a.getStickerId());
  return new StickerCollectionSnapshot(owner,owned,assigned,catalog.all().size());
 }
 public List<StickerDefinition> missing(String owner){List<StickerDefinition> out=new ArrayList<StickerDefinition>();Set<String> owned=ownership.stickersFor(owner);for(StickerDefinition d:catalog.enabled())if(!owned.contains(d.getId()))out.add(d);return Collections.unmodifiableList(out);}
}