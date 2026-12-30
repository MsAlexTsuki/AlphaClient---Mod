package com.alpharip.staffmod.Prototypes.Back;
import java.util.List;
import java.util.UUID;
/** Validates and coordinates record lifecycle, search, snapshots and diagnostics. */
public final class BackService {
 private final BackSettings settings; private final BackRepository repository; private final BackEventLog log; private final BackValidator validator=new BackValidator(); private final BackFilter filter=new BackFilter(); private final BackAnalytics analytics=new BackAnalytics();
 public BackService(BackSettings settings,BackRepository repository,BackEventLog log){if(settings==null||repository==null||log==null)throw new IllegalArgumentException("Dependencies are required");this.settings=settings;this.repository=repository;this.log=log;}
 public synchronized BackResult addRecord(String text){List<String> errors=validator.validate(text,settings.getMaxRecordLength());if(!errors.isEmpty()){log.add(new BackEvent(BackEventType.INVALID_REQUEST,"",errors.get(0),System.currentTimeMillis()));return new BackResult(BackResultCode.INVALID_INPUT,errors.get(0),null);}BackRecord r=new BackRecord(UUID.randomUUID().toString(),text,System.currentTimeMillis());if(!repository.add(r,settings.getMaxRecords())){log.add(new BackEvent(BackEventType.CAPACITY_REACHED,"","Record capacity reached",System.currentTimeMillis()));return new BackResult(BackResultCode.CAPACITY_REACHED,"Record capacity reached",null);}log.add(new BackEvent(BackEventType.RECORD_ADDED,r.getId(),"Record added",r.getCreatedAt()));return new BackResult(BackResultCode.ACCEPTED,"Record added",r);}
 public synchronized BackResult removeRecord(String id){if(id==null||id.trim().isEmpty())return new BackResult(BackResultCode.INVALID_INPUT,"Record ID is required",null);BackRecord r=repository.find(id);if(r==null)return new BackResult(BackResultCode.NOT_FOUND,"Record not found",null);repository.remove(id);log.add(new BackEvent(BackEventType.RECORD_REMOVED,id,"Record removed",System.currentTimeMillis()));return new BackResult(BackResultCode.ACCEPTED,"Record removed",r);}
 public synchronized BackResult clearRecords(){repository.clear();log.add(new BackEvent(BackEventType.RECORDS_CLEARED,"","All records cleared",System.currentTimeMillis()));return new BackResult(BackResultCode.CLEARED,"Records cleared",null);}
 public synchronized List<BackRecord> records(){return repository.all();}
 public synchronized List<BackRecord> search(String text){return filter.apply(repository.all(),new BackQuery(text,settings.getMaxSearchResults()));}
 public synchronized BackSnapshot snapshot(){List<BackRecord> all=repository.all();return new BackSnapshot(all,analytics.calculate(all));}
 public synchronized BackStatistics statistics(){return analytics.calculate(repository.all());}
 public synchronized BackEventLog getEventLog(){return log;}
}