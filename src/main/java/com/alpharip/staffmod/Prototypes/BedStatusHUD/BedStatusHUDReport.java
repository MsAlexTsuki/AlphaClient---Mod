package com.alpharip.staffmod.Prototypes.BedStatusHUD;
/** Human-readable diagnostics; configuration strings are reported literally. */
public final class BedStatusHUDReport {
 public String format(BedStatusHUDSnapshot s){
  if(s==null)return "Bed Status HUD: no settings snapshot available.";
  return "Bed Status HUD Settings\nEnabled: "+s.isEnabled()+"\nStyle value: "+String.valueOf(s.getStyle())+"\nTarget ID value: "+String.valueOf(s.getTargetId())+"\nRevision: "+s.getRevision()+"\nHUD runtime integration: not connected.";
 }
 public String format(BedStatusHUDRenderData d){
  if(d==null)return "Bed Status HUD render data: unavailable.";
  return "Bed Status HUD Render Data\nEnabled: "+d.isEnabled()+"\nStyle value: "+String.valueOf(d.getStyle())+"\nTarget ID value: "+String.valueOf(d.getTargetId())+"\nSettings revision: "+d.getSettingsRevision();
 }
}