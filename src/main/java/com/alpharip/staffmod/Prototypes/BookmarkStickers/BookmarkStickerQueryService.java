package com.alpharip.staffmod.prototypes.bookmarkstickers;
import java.util.*;
public final class BookmarkStickerQueryService {
 private final BookmarkRepository bookmarks;private final BookmarkStickerRepository assignments;
 public BookmarkStickerQueryService(BookmarkRepository b,BookmarkStickerRepository a){if(b==null||a==null)throw new IllegalArgumentException("dependencies required");bookmarks=b;assignments=a;}
 public List<StickerAssignment> search(String owner,BookmarkStickerFilter f){
  List<StickerAssignment> out=new ArrayList<StickerAssignment>();String text=f==null?null:f.getText();
  for(StickerAssignment a:assignments.snapshot().values()){
   BookmarkRecord b=bookmarks.get(a.getBookmarkId());if(b==null)continue;
   if(owner!=null&&!owner.equals(a.getOwnerId()))continue;
   if(f!=null&&f.getOwnerId()!=null&&!f.getOwnerId().equals(a.getOwnerId()))continue;
   if(f!=null&&f.getStickerId()!=null&&!f.getStickerId().equals(a.getStickerId()))continue;
   if(text!=null&&!b.getLabel().toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT))&&!a.getBookmarkId().toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT)))continue;
   out.add(a);
  }
  return Collections.unmodifiableList(out);
 }
}