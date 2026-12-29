package com.alpharip.staffmod.automaticminecraftusernameupdates;

import java.util.List;
/** Coordinates caller-driven observations; it does not fetch account data itself. */
public final class UsernameUpdateService {
 private final UsernameUpdateRepository repository;private final UsernameUpdateValidator validator=new UsernameUpdateValidator();private final UsernameUpdateIdGenerator ids=new UsernameUpdateIdGenerator();private final UsernameUpdateEventLog events=new UsernameUpdateEventLog(250);private boolean enabled=true;
 public UsernameUpdateService(){this(new InMemoryUsernameUpdateRepository());}
 public UsernameUpdateService(UsernameUpdateRepository repository){this.repository=repository==null?new InMemoryUsernameUpdateRepository():repository;}
 public synchronized void setEnabled(boolean v){enabled=v;}public synchronized boolean isEnabled(){return enabled;}
 public synchronized UsernameUpdateResult observe(UsernameUpdateContext c){
  if(!enabled)return UsernameUpdateResult.disabled();UsernameUpdateResultCode invalid=validator.validate(c);
  if(invalid!=null)return record(new UsernameUpdateResult(invalid,null,"Observation rejected: "+invalid),c==null?null:c.getAccountKey(),c==null?0L:c.getObservedAt());
  String key=c.getAccountKey().trim(),name=c.getUsername().trim();UsernameIdentity old=repository.findCurrent(key);
  if(old==null){repository.saveCurrent(new UsernameIdentity(key,name,c.getObservedAt()));return record(new UsernameUpdateResult(UsernameUpdateResultCode.INITIALIZED,null,"Initial username stored; no previous value was available."),key,c.getObservedAt());}
  if(old.getUsername().equals(name)){repository.saveCurrent(new UsernameIdentity(key,name,c.getObservedAt()));return record(new UsernameUpdateResult(UsernameUpdateResultCode.UNCHANGED,null,"Username is unchanged."),key,c.getObservedAt());}
  UsernameUpdateRecord change=new UsernameUpdateRecord(ids.nextId(),key,old.getUsername(),name,c.getObservedAt());repository.addRecord(change);repository.saveCurrent(new UsernameIdentity(key,name,c.getObservedAt()));return record(new UsernameUpdateResult(UsernameUpdateResultCode.UPDATED,change,"Username change recorded."),key,c.getObservedAt());
 }
 private UsernameUpdateResult record(UsernameUpdateResult r,String key,long at){events.add(new UsernameUpdateEvent(r.getCode(),key,r.getMessage(),at));return r;}
 public synchronized List<UsernameUpdateRecord> query(UsernameUpdateQuery q){return new UsernameUpdateFilter().apply(repository.getRecords(),q);}
 public synchronized UsernameUpdateSnapshot snapshot(){return new UsernameUpdateSnapshot(repository.getIdentities(),repository.getRecords(),events.snapshot());}
 public synchronized void clear(){repository.clear();events.clear();}
}
