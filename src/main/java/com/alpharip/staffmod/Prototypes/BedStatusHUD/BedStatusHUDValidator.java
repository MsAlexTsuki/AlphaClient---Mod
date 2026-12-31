package com.alpharip.staffmod.Prototypes.BedStatusHUD;
import java.util.ArrayList;import java.util.List;
/** Conservative validation: the source defines no style catalogue or target ID format. */
public final class BedStatusHUDValidator {
 public BedStatusHUDValidation validate(BedStatusHUDConfiguration c){
  List<BedStatusHUDIssue> issues=new ArrayList<BedStatusHUDIssue>();
  if(c==null)issues.add(new BedStatusHUDIssue("CONFIGURATION_REQUIRED","A Bed Status HUD configuration is required."));
  return new BedStatusHUDValidation(issues);
 }
}