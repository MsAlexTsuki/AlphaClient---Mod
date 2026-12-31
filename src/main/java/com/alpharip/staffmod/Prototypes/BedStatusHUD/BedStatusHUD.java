package com.alpharip.staffmod.staffops.ideas;
import com.alpharip.staffmod.Prototypes.BedStatusHUD.BedStatusHUDSnapshot;
/** Compatibility facade preserving the original public configuration fields. */
public class BedStatusHUD {
 public boolean enabled=true; public String style="default"; public String targetId="";
 public BedStatusHUDSnapshot snapshot(){return new BedStatusHUDSnapshot(enabled,style,targetId,0L);}
}