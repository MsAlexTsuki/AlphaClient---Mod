package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

import java.time.MonthDay;
public final class AnniversaryDateEntry {
 private final String id,label; private final MonthDay date; private final boolean enabled;
 public AnniversaryDateEntry(String id,String label,MonthDay date,boolean enabled){
  if(id==null||id.trim().isEmpty()||label==null||label.trim().isEmpty()||date==null)throw new IllegalArgumentException("ID, label and date required");
  this.id=id.trim();this.label=label.trim();this.date=date;this.enabled=enabled;
 }
 public String getId(){return id;} public String getLabel(){return label;} public MonthDay getDate(){return date;} public boolean isEnabled(){return enabled;}
}
