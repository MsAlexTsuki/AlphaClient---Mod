package com.alpharip.staffmod.prototypes.bookmarkstickers;

import java.util.Set;

public interface StickerOwnershipStore {
 boolean owns(String ownerId,String stickerId);
 boolean grant(StickerOwnership ownership);
 boolean revoke(String ownerId,String stickerId);
 Set<String> stickersFor(String ownerId);
}