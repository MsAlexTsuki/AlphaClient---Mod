package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
public final class MediaSortService {
 public List<MediaItem> sort(List<MediaItem> items,final MediaSortOrder order){List<MediaItem> out=new ArrayList<MediaItem>(items==null?Collections.<MediaItem>emptyList():items);final MediaSortOrder selected=order==null?MediaSortOrder.NEWEST_FIRST:order;Collections.sort(out,new Comparator<MediaItem>(){public int compare(MediaItem a,MediaItem b){switch(selected){case TITLE_ASCENDING:return a.getTitle().compareToIgnoreCase(b.getTitle());case TITLE_DESCENDING:return b.getTitle().compareToIgnoreCase(a.getTitle());case OLDEST_FIRST:return Long.compare(a.getCreatedAt(),b.getCreatedAt());default:return Long.compare(b.getCreatedAt(),a.getCreatedAt());}}});return Collections.unmodifiableList(out);}
}
