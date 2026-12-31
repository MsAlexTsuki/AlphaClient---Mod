package com.alpharip.staffmod.automaticminecraftusernameupdates;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable view of current observed identities, changes and local diagnostics. */
public final class UsernameUpdateSnapshot {
 private final List<UsernameIdentity> identities;private final List<UsernameUpdateRecord> records;private final List<UsernameUpdateEvent> events;
 public UsernameUpdateSnapshot(List<UsernameIdentity> i,List<UsernameUpdateRecord> r,List<UsernameUpdateEvent> e){identities=copy(i);records=copy(r);events=copy(e);}
 private static <T> List<T> copy(List<T> v){return Collections.unmodifiableList(v==null?new ArrayList<T>():new ArrayList<T>(v));}
 public List<UsernameIdentity> getIdentities(){return identities;}public List<UsernameUpdateRecord> getRecords(){return records;}public List<UsernameUpdateEvent> getEvents(){return events;}
}
