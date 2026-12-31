package com.alpharip.staffmod.prototypes.bookmarkstickers;
public final class BookmarkStickerController {
 private final StickerAssignmentService assignments;private final StickerCatalog catalog;private final BookmarkStickerRepository repository;
 public BookmarkStickerController(StickerAssignmentService s,StickerCatalog c,BookmarkStickerRepository r){if(s==null||c==null||r==null)throw new IllegalArgumentException("dependencies required");assignments=s;catalog=c;repository=r;}
 public AssignmentResult assign(String owner,String bookmark,String sticker,long now,boolean requireOwned){return assignments.assign(owner,bookmark,sticker,now,requireOwned);}
 public AssignmentResult remove(String owner,String bookmark,long now){return assignments.remove(owner,bookmark,now);}
 public StickerViewModel view(String bookmark){String id=repository.getStickerId(bookmark);StickerDefinition d=catalog.get(id);return new StickerViewModel(bookmark,id,d==null?null:d.getName(),d==null?null:d.getRarity().name(),id!=null);}
}