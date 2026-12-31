package com.alpharip.staffmod.Prototypes.BedStatusHUD;
/** Converts a validated settings snapshot into renderer-neutral transfer data. */
public final class BedStatusHUDRenderDataFactory {
 private final BedStatusHUDValidator validator=new BedStatusHUDValidator();
 public BedStatusHUDRenderData create(BedStatusHUDSnapshot s){
  if(s==null)return null;BedStatusHUDConfiguration c=s.toConfiguration();if(!validator.validate(c).isValid())return null;
  return new BedStatusHUDRenderData(c.isEnabled(),c.getStyle(),c.getTargetId(),s.getRevision());
 }
}