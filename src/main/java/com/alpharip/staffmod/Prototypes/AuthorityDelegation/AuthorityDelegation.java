package com.alpharip.staffmod.authoritydelegation;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Compatibility facade preserving the original enabled flag and record-list API. */
public final class AuthorityDelegation {
 private boolean enabled=true;private final List<String> records=new ArrayList<String>();private final DelegationService service=DelegationService.createDefault();
 public boolean isEnabled(){return enabled;}public void setEnabled(boolean v){enabled=v;}
 public synchronized void addRecord(String r){if(r!=null&&!r.trim().isEmpty())records.add(r);}
 public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public synchronized void clearRecords(){records.clear();}public DelegationService getService(){return service;}
}