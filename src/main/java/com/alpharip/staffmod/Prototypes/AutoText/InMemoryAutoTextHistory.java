package com.alpharip.staffmod.autotext;

import java.util.*;
public final class InMemoryAutoTextHistory implements AutoTextHistory {
 private final Deque<AutoTextUsageRecord> records=new ArrayDeque<AutoTextUsageRecord>();private final int capacity;
 public InMemoryAutoTextHistory(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity");this.capacity=capacity;}
 public synchronized void record(AutoTextUsageRecord r){if(r==null)throw new IllegalArgumentException("record");records.addFirst(r);while(records.size()>capacity)records.removeLast();}
 public synchronized List<AutoTextUsageRecord> recent(int limit){if(limit<0)throw new IllegalArgumentException("limit");List<AutoTextUsageRecord> out=new ArrayList<AutoTextUsageRecord>();for(AutoTextUsageRecord r:records){if(out.size()>=limit)break;out.add(r);}return Collections.unmodifiableList(out);}
}