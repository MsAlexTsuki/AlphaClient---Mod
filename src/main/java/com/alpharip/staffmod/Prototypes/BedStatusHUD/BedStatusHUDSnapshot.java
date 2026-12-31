package com.alpharip.staffmod.Prototypes.BedStatusHUD;
/** Immutable point-in-time settings copy. */
public final class BedStatusHUDSnapshot {
 private final boolean enabled;private final String style,targetId;private final long revision;
 public BedStatusHUDSnapshot(boolean enabled,String style,String targetId,long revision){this.enabled=enabled;this.style=style;this.targetId=targetId;this.revision=revision;}
 public boolean isEnabled(){return enabled;}public String getStyle(){return style;}public String getTargetId(){return targetId;}public long getRevision(){return revision;}
 public BedStatusHUDConfiguration toConfiguration(){return new BedStatusHUDConfiguration(enabled,style,targetId);}
}