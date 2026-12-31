package com.alpharip.staffmod.prototypes.bookmarkstickers;

public final class StickerAssignmentService {
 private final BookmarkRepository bookmarks;private final StickerCatalog catalog;private final StickerOwnershipStore ownership;
 private final BookmarkStickerRepository assignments;private final StickerAssignmentValidator validator;private final StickerHistoryService history;
 public StickerAssignmentService(BookmarkRepository b,StickerCatalog c,StickerOwnershipStore o,BookmarkStickerRepository a,StickerAssignmentValidator v,StickerHistoryService h){
  if(b==null||c==null||o==null||a==null||v==null||h==null)throw new IllegalArgumentException("dependencies required");
  bookmarks=b;catalog=c;ownership=o;assignments=a;validator=v;history=h;
 }
 public synchronized AssignmentResult assign(String owner,String bookmarkId,String stickerId,long now,boolean requireOwned){
  BookmarkRecord b=bookmarks.get(bookmarkId);AssignmentStatus failure=validator.validate(b,owner,stickerId,catalog,ownership,requireOwned);
  if(failure!=null)return new AssignmentResult(failure,null,failure.name());
  if(assignments.getStickerId(bookmarkId)!=null)return new AssignmentResult(AssignmentStatus.ALREADY_ASSIGNED,null,"Bookmark already has a sticker");
  StickerAssignment a=new StickerAssignment(bookmarkId,owner,stickerId,now);
  if(!assignments.assign(a))return new AssignmentResult(AssignmentStatus.ALREADY_ASSIGNED,null,"Bookmark already has a sticker");
  history.record("ASSIGNED",a,now);return new AssignmentResult(AssignmentStatus.ASSIGNED,a,"Sticker assigned");
 }
 public synchronized AssignmentResult remove(String owner,String bookmarkId,long now){
  BookmarkRecord b=bookmarks.get(bookmarkId);if(b==null)return new AssignmentResult(AssignmentStatus.BOOKMARK_NOT_FOUND,null,"Bookmark not found");
  if(owner==null||!b.getOwnerId().equals(owner))return new AssignmentResult(AssignmentStatus.NOT_BOOKMARK_OWNER,null,"Bookmark owner mismatch");
  StickerAssignment a=assignments.remove(bookmarkId,now);if(a==null)return new AssignmentResult(AssignmentStatus.NOT_ASSIGNED,null,"No sticker assigned");
  history.record("REMOVED",a,now);return new AssignmentResult(AssignmentStatus.REMOVED,a,"Sticker removed");
 }
}