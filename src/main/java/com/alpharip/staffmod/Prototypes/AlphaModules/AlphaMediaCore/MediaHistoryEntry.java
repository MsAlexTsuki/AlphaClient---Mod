package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

public final class MediaHistoryEntry {
 private final String mediaId,viewer;private final long viewedAt;
 public MediaHistoryEntry(String id,String viewer,long at){mediaId=MediaValidator.required(id,"mediaId");this.viewer=MediaValidator.optional(viewer);MediaValidator.timestamp(at);viewedAt=at;}
 public String getMediaId(){return mediaId;}public String getViewer(){return viewer;}public long getViewedAt(){return viewedAt;}
}
