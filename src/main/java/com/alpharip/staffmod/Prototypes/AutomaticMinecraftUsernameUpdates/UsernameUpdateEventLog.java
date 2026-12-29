package com.alpharip.staffmod.automaticminecraftusernameupdates;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Bounded process-local diagnostics; not a security audit log. */
public final class UsernameUpdateEventLog {
 private final int capacity;private final List<UsernameUpdateEvent> events=new ArrayList<UsernameUpdateEvent>();
 public UsernameUpdateEventLog(int capacity){this.capacity=Math.max(1,capacity);}
 public synchronized void add(UsernameUpdateEvent e){if(e==null)return;events.add(e);while(events.size()>capacity)events.remove(0);}
 public synchronized List<UsernameUpdateEvent> snapshot(){return Collections.unmodifiableList(new ArrayList<UsernameUpdateEvent>(events));}
 public synchronized void clear(){events.clear();}
}
