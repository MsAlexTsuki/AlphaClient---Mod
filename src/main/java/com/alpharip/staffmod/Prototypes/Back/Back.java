package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Compatibility copy of the original Back data holder. */
public class Back {
 private boolean enabled=true;
 private final List<String> records=new ArrayList<String>();
 public synchronized boolean isEnabled(){return enabled;}
 public synchronized void setEnabled(boolean enabled){this.enabled=enabled;}
 public synchronized void addRecord(String record){if(record!=null&&!record.trim().isEmpty())records.add(record);}
 public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public synchronized void clearRecords(){records.clear();}
}