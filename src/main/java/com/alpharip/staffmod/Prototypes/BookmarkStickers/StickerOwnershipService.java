package com.alpharip.staffmod.prototypes.bookmarkstickers;
public final class StickerOwnershipService {
 private final StickerCatalog catalog;private final StickerOwnershipStore store;
 public StickerOwnershipService(StickerCatalog catalog,StickerOwnershipStore store){if(catalog==null||store==null)throw new IllegalArgumentException("dependencies required");this.catalog=catalog;this.store=store;}
 public boolean grant(String owner,String sticker,String source,long now){
  StickerDefinition definition=catalog.get(sticker);if(definition==null||!definition.isEnabled())return false;
  return store.grant(new StickerOwnership(owner,sticker,source,now));
 }
 public boolean revoke(String owner,String sticker){return store.revoke(owner,sticker);}
 public boolean owns(String owner,String sticker){return store.owns(owner,sticker);}
}