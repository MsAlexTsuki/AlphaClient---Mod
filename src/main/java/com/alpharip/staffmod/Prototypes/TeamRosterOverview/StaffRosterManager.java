package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.util.*;
/** Compatibility facade preserving the original enabled flag and string-record API. */
public class StaffRosterManager {
 private boolean enabled=true;private final List<String> records=new ArrayList<String>();
 public synchronized boolean isEnabled(){return enabled;}public synchronized void setEnabled(boolean value){enabled=value;}
 public synchronized void addRecord(String record){if(record!=null&&!record.trim().isEmpty())records.add(record);}
 public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public synchronized void clearRecords(){records.clear();}
}
