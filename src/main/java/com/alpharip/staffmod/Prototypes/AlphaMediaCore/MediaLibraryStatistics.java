package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.List;
public final class MediaLibraryStatistics {
 private final int total,images,videos,favorites;
 public MediaLibraryStatistics(List<MediaItem> items,int favoriteCount){int i=0,v=0,t=0;if(items!=null)for(MediaItem m:items){if(m==null)continue;t++;if(m.getType()==MediaType.IMAGE||m.getType()==MediaType.SCREENSHOT)i++;if(m.getType()==MediaType.VIDEO)v++;}total=t;images=i;videos=v;favorites=Math.max(0,favoriteCount);}
 public int getTotal(){return total;}public int getImages(){return images;}public int getVideos(){return videos;}public int getFavorites(){return favorites;}
}
