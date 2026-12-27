package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

import java.time.LocalDate;
import java.util.*;
public final class AnniversaryFireworksSnapshot {
 private final LocalDate date; private final boolean enabled; private final List<AnniversaryDateEntry> entries;
 public AnniversaryFireworksSnapshot(LocalDate date,boolean enabled,List<AnniversaryDateEntry> entries){
  if(date==null||entries==null)throw new IllegalArgumentException("date/entries required");
  this.date=date;this.enabled=enabled;this.entries=Collections.unmodifiableList(new ArrayList<AnniversaryDateEntry>(entries));
 }
 public LocalDate getDate(){return date;} public boolean isEnabled(){return enabled;} public List<AnniversaryDateEntry> getEntries(){return entries;}
}
