package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable catalog view for a future UI. */
public final class MediaCatalogSnapshot {
 private final List<MediaItem> items;private final int images,videos,other;
 public MediaCatalogSnapshot(List<MediaItem> source){List<MediaItem> copy=new ArrayList<MediaItem>(source==null?Collections.<MediaItem>emptyList():source);items=Collections.unmodifiableList(copy);int i=0,v=0,o=0;for(MediaItem m:copy){if(m.getType()==MediaType.IMAGE||m.getType()==MediaType.SCREENSHOT)i++;else if(m.getType()==MediaType.VIDEO)v++;else o++;}images=i;videos=v;other=o;}
 public List<MediaItem> getItems(){return items;}public int getImageCount(){return images;}public int getVideoCount(){return videos;}public int getOtherCount(){return other;}public int getTotalCount(){return items.size();}
}
