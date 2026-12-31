package com.alpharip.staffmod.Prototypes.AppealReopen;
import java.util.*;
/** Compatibility facade preserving the original idea API. */
public final class AppealReopen {private final List<String> records=new ArrayList<String>();private boolean enabled=true;
 public synchronized void addRecord(String v){if(v!=null&&!v.trim().isEmpty())records.add(v);}public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public synchronized boolean isEnabled(){return enabled;}public synchronized void setEnabled(boolean v){enabled=v;}public synchronized void clear(){records.clear();}}
