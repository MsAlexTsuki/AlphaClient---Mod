package com.alpharip.staffmod.Prototypes.BedStatusHUD;
/** Optional synchronized process-local settings owner. */
public final class BedStatusHUDSettingsService {
 private boolean enabled=true;private String style="default",targetId="";private long revision;private final BedStatusHUDValidator validator=new BedStatusHUDValidator();
 public synchronized BedStatusHUDSnapshot snapshot(){return new BedStatusHUDSnapshot(enabled,style,targetId,revision);}
 public synchronized BedStatusHUDResult apply(BedStatusHUDConfiguration c){
  BedStatusHUDValidation v=validator.validate(c);if(!v.isValid())return new BedStatusHUDResult(false,"VALIDATION_FAILED","Configuration was not changed.",v,snapshot());
  boolean changed=enabled!=c.isEnabled()||!same(style,c.getStyle())||!same(targetId,c.getTargetId());
  enabled=c.isEnabled();style=c.getStyle();targetId=c.getTargetId();if(changed)revision++;
  return new BedStatusHUDResult(true,"APPLIED",changed?"Configuration updated.":"Configuration already matched.",v,snapshot());
 }
 private boolean same(String a,String b){return a==null?b==null:a.equals(b);}
}