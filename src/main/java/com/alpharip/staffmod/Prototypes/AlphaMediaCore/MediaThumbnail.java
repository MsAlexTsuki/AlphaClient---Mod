package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

/** Future UI thumbnail descriptor; no image decoding or generation is performed. */
public final class MediaThumbnail {
 private final String mediaId,reference;private final int width,height;
 public MediaThumbnail(String id,String reference,int width,int height){mediaId=MediaValidator.required(id,"mediaId");this.reference=MediaValidator.optional(reference);if(width<0||height<0)throw new IllegalArgumentException("dimensions cannot be negative");this.width=width;this.height=height;}
 public String getMediaId(){return mediaId;}public String getReference(){return reference;}public int getWidth(){return width;}public int getHeight(){return height;}
}
