package com.alpharip.staffmod.automaticminecraftusernameupdates;

import java.util.ArrayList;import java.util.Collections;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;
/** Synchronized process-local repository; data is lost when the process exits. */
public final class InMemoryUsernameUpdateRepository implements UsernameUpdateRepository {
 private final Map<String,UsernameIdentity> current=new LinkedHashMap<String,UsernameIdentity>();private final List<UsernameUpdateRecord> records=new ArrayList<UsernameUpdateRecord>();
 public synchronized UsernameIdentity findCurrent(String key){return key==null?null:current.get(key);}
 public synchronized void saveCurrent(UsernameIdentity identity){if(identity!=null)current.put(identity.getAccountKey(),identity);}
 public synchronized void addRecord(UsernameUpdateRecord record){if(record!=null)records.add(record);}
 public synchronized List<UsernameUpdateRecord> getRecords(){return Collections.unmodifiableList(new ArrayList<UsernameUpdateRecord>(records));}
 public synchronized List<UsernameIdentity> getIdentities(){return Collections.unmodifiableList(new ArrayList<UsernameIdentity>(current.values()));}
 public synchronized void clear(){current.clear();records.clear();}
}
