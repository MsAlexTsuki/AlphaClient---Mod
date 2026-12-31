package com.alpharip.staffmod.Prototypes.BanDurationReview;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Bounded, process-local history; not durable storage. */
public final class InMemoryBanDurationReviewHistory implements BanDurationReviewHistory {
 private final int capacity;private final List<BanDurationReviewEntry> entries=new ArrayList<BanDurationReviewEntry>();
 public InMemoryBanDurationReviewHistory(int capacity){if(capacity<1)throw new IllegalArgumentException("Capacity must be positive.");this.capacity=capacity;}
 public synchronized void add(BanDurationReviewEntry e){if(e==null)return;entries.add(0,e);while(entries.size()>capacity)entries.remove(entries.size()-1);}
 public synchronized List<BanDurationReviewEntry> snapshot(){return Collections.unmodifiableList(new ArrayList<BanDurationReviewEntry>(entries));}
 public synchronized void clear(){entries.clear();}
}
