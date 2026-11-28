package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.util.*;
/** Search by visible name or registry id, with category/favourite filters. */
public final class SIItemSearchService {
 public List<SIItemEntry> search(List<SIItemEntry> source,SIItemSearchQuery q,SIFavoritesStore fav){List<SIItemEntry> r=new ArrayList<SIItemEntry>();if(source==null||q==null)return r;for(SIItemEntry e:source){if(e==null)continue;if(!"*".equals(q.getCategory())&&!q.getCategory().equals(e.getCategory()))continue;if(q.isFavouritesOnly()&&(fav==null||!fav.contains(e.getId(),e.getStack())))continue;String n=q.getText();if(!n.isEmpty()&&!e.getName().toLowerCase().contains(n)&&!e.getId().toLowerCase().contains(n))continue;r.add(e);}Collections.sort(r,(a,b)->a.getName().compareToIgnoreCase(b.getName()));return r;}
}