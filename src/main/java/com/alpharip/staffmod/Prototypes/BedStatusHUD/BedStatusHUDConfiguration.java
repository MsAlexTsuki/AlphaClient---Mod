package com.alpharip.staffmod.Prototypes.BedStatusHUD;
/** Immutable representation of the three configuration fields in the original idea. */
public final class BedStatusHUDConfiguration {
 private final boolean enabled;private final String style,targetId;
 public BedStatusHUDConfiguration(boolean enabled,String style,String targetId){this.enabled=enabled;this.style=style;this.targetId=targetId;}
 public boolean isEnabled(){return enabled;}public String getStyle(){return style;}public String getTargetId(){return targetId;}
}