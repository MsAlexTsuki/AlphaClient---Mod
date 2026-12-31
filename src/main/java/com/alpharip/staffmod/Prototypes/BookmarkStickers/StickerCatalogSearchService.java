package com.alpharip.staffmod.prototypes.bookmarkstickers;
import java.util.*;
public final class StickerCatalogSearchService {
 private final StickerCatalog catalog;
 public StickerCatalogSearchService(StickerCatalog catalog){if(catalog==null)throw new IllegalArgumentException("catalog required");this.catalog=catalog;}
 public List<StickerDefinition> search(String text,StickerCategory category,StickerRarity rarity){
  List<StickerDefinition> out=new ArrayList<StickerDefinition>();String q=text==null?"":text.trim().toLowerCase(Locale.ROOT);
  for(StickerDefinition d:catalog.enabled()){
   if(category!=null&&d.getCategory()!=category)continue;if(rarity!=null&&d.getRarity()!=rarity)continue;
   if(!q.isEmpty()&&!d.getId().toLowerCase(Locale.ROOT).contains(q)&&!d.getName().toLowerCase(Locale.ROOT).contains(q)&&!d.getDescription().toLowerCase(Locale.ROOT).contains(q))continue;
   out.add(d);
  }return Collections.unmodifiableList(out);
 }
}