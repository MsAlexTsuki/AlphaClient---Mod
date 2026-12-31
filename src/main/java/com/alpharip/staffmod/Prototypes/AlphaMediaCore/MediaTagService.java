package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
public final class MediaTagService {
 public List<String> parse(String tags){Set<String> out=new LinkedHashSet<String>();if(tags!=null)for(String tag:tags.split(",")){String v=tag.trim();if(!v.isEmpty())out.add(v);}return Collections.unmodifiableList(new ArrayList<String>(out));}
 public boolean containsTag(MediaItem item,String tag){if(item==null||tag==null)return false;for(String value:parse(item.getTags()))if(value.equalsIgnoreCase(tag.trim()))return true;return false;}
}
