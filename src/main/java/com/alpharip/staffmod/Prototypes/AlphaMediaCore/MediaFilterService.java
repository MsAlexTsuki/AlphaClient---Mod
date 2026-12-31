package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class MediaFilterService {
 public List<MediaItem> filter(List<MediaItem> items,MediaType type,MediaVisibility visibility,String author){List<MediaItem> out=new ArrayList<MediaItem>();if(items==null)return Collections.unmodifiableList(out);for(MediaItem m:items){if(m==null)continue;if(type!=null&&m.getType()!=type)continue;if(visibility!=null&&m.getVisibility()!=visibility)continue;if(author!=null&&!author.trim().isEmpty()&&!author.equalsIgnoreCase(m.getAuthor()))continue;out.add(m);}return Collections.unmodifiableList(out);}
}
