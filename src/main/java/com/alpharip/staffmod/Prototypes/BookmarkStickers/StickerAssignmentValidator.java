package com.alpharip.staffmod.prototypes.bookmarkstickers;

public final class StickerAssignmentValidator {
 public AssignmentStatus validate(BookmarkRecord bookmark,String owner,String sticker,StickerCatalog catalog,StickerOwnershipStore ownership,boolean requireOwned){
  if(bookmark==null)return AssignmentStatus.BOOKMARK_NOT_FOUND;
  if(owner==null||owner.trim().isEmpty()||sticker==null||sticker.trim().isEmpty())return AssignmentStatus.INVALID_INPUT;
  if(!bookmark.getOwnerId().equals(owner.trim()))return AssignmentStatus.NOT_BOOKMARK_OWNER;
  StickerDefinition d=catalog.get(sticker.trim());if(d==null)return AssignmentStatus.STICKER_NOT_FOUND;
  if(!d.isEnabled())return AssignmentStatus.STICKER_DISABLED;
  if(requireOwned&&!ownership.owns(owner.trim(),sticker.trim()))return AssignmentStatus.STICKER_NOT_OWNED;
  return null;
 }
}