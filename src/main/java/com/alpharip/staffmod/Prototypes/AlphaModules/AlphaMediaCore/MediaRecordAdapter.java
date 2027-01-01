package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

/** Adapter preserving legacy string records as catalog-independent labels. */
public final class MediaRecordAdapter {
 public MediaItem fromRecord(String id,String record,long now){String value=MediaValidator.required(record,"record");return new MediaItem(id,value,"Legacy AlphaMediaCore record","","",MediaType.OTHER,MediaVisibility.PRIVATE,"legacy",now,now);}
 public String toRecord(MediaItem item){if(item==null)throw new IllegalArgumentException("item required");return item.getTitle();}
}
