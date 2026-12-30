package com.alpharip.staffmod.detectioncenter.permissionguard;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
/** Feature service joining record validation, bounded storage, querying and analytics for DetectionPermissionGuard. */
public final class PermissionGuardService {
 private final PermissionGuardRepository repository; private final AtomicLong sequence=new AtomicLong();
 public PermissionGuardService(){this(2000);} public PermissionGuardService(int capacity){repository=new PermissionGuardRepository(capacity);}
 public PermissionGuardRecord record(String kind,String payload,long timestampMillis){
  PermissionGuardRecord value=new PermissionGuardRecord("PermissionGuard-"+sequence.incrementAndGet(),kind,timestampMillis,payload);
  if(!repository.save(value))throw new IllegalStateException("Could not store DetectionPermissionGuard record");
  return value;
 }
 public PermissionGuardRecord recordPermissionCheck(long timestampMillis, String permission, boolean allowed){return record(allowed ? "ALLOWED" : "DENIED", permission, timestampMillis);}
 public List<PermissionGuardRecord> search(PermissionGuardQuery query){return repository.query(query);}
 public List<PermissionGuardRecord> snapshot(){return repository.snapshot();}
 public PermissionGuardAnalytics.Report analyze(){return new PermissionGuardAnalytics().analyze(repository.snapshot());}
 public int size(){return repository.size();}
 public void clear(){repository.clear();}
 public PermissionGuardRepository getRepository(){return repository;}
}