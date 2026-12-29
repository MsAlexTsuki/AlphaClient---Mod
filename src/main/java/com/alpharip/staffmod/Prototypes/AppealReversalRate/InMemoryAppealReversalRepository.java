package com.alpharip.staffmod.Prototypes.AppealReversalRate;

import java.util.*;
public final class InMemoryAppealReversalRepository implements AppealReversalRepository {
 private final int limit;private final List<AppealReversalRecord> records=new ArrayList<AppealReversalRecord>();
 public InMemoryAppealReversalRepository(int n){limit=Math.max(1,n);}
 public synchronized boolean add(AppealReversalRecord r){if(records.size()>=limit)return false;for(AppealReversalRecord x:records)if(x.getRecordId().equals(r.getRecordId()))return false;records.add(r);return true;}
 public synchronized List<AppealReversalRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<AppealReversalRecord>(records));}
 public synchronized void clear(){records.clear();}
}