package com.alpharip.staffmod.prototypes.bookmarkstickers;
import java.util.*;
public final class StickerExportFormatter {
 public String assignmentsCsv(Collection<StickerAssignment> rows){
  StringBuilder out=new StringBuilder("bookmark_id,owner_id,sticker_id,assigned_at\n");
  if(rows!=null)for(StickerAssignment a:rows)out.append(cell(a.getBookmarkId())).append(',').append(cell(a.getOwnerId())).append(',').append(cell(a.getStickerId())).append(',').append(a.getAssignedAt()).append('\n');
  return out.toString();
 }
 public String historyCsv(Collection<StickerHistoryEntry> rows){
  StringBuilder out=new StringBuilder("action,bookmark_id,owner_id,sticker_id,timestamp\n");
  if(rows!=null)for(StickerHistoryEntry e:rows)out.append(cell(e.getAction())).append(',').append(cell(e.getBookmarkId())).append(',').append(cell(e.getOwnerId())).append(',').append(cell(e.getStickerId())).append(',').append(e.getTimestamp()).append('\n');
  return out.toString();
 }
 private String cell(String s){return "\""+(s==null?"":s.replace("\"","\"\""))+"\"";}
}