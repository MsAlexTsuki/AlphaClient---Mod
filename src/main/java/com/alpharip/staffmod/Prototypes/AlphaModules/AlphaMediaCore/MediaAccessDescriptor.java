package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

/** Descriptive visibility metadata only; does not authorize or deny access. */
public final class MediaAccessDescriptor {
 private final MediaVisibility visibility;private final String owner;
 public MediaAccessDescriptor(MediaVisibility visibility,String owner){this.visibility=visibility==null?MediaVisibility.PRIVATE:visibility;this.owner=MediaValidator.optional(owner);}
 public MediaVisibility getVisibility(){return visibility;}public String getOwner(){return owner;}
 public boolean isPublic(){return visibility==MediaVisibility.PUBLIC;}
}
