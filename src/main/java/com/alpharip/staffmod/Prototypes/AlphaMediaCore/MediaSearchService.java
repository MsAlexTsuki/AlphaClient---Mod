package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
public final class MediaSearchService {
 public List<MediaItem> search(List<MediaItem> items,String query){List<MediaItem> out=new ArrayList<MediaItem>();if(items==null)return Collections.unmodifiableList(out);String q=query==null?"":query.trim().toLowerCase(Locale.ROOT);for(MediaItem m:items)if(m!=null&&(q.isEmpty()||m.getTitle().toLowerCase(Locale.ROOT).contains(q)||m.getDescription().toLowerCase(Locale.ROOT).contains(q)||m.getAuthor().toLowerCase(Locale.ROOT).contains(q)||m.getTags().toLowerCase(Locale.ROOT).contains(q)))out.add(m);return Collections.unmodifiableList(out);}
}
