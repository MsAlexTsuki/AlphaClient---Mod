package com.alpharip.staffmod.Prototypes.BedStatusHUD;
/** Renderer-neutral data; style and targetId are carried through without interpretation. */
public final class BedStatusHUDRenderData {
 private final boolean enabled;private final String style,targetId;private final long revision;
 public BedStatusHUDRenderData(boolean enabled,String style,String targetId,long revision){this.enabled=enabled;this.style=style;this.targetId=targetId;this.revision=revision;}
 public boolean isEnabled(){return enabled;}public String getStyle(){return style;}public String getTargetId(){return targetId;}public long getSettingsRevision(){return revision;}
}