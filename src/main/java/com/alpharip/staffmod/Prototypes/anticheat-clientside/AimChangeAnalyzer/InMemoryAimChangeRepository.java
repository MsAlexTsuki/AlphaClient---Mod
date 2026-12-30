package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Synchronized bounded in-memory storage; oldest samples are evicted first. */
public final class InMemoryAimChangeRepository implements AimChangeRepository {
 private final int capacity; private final List<AimChangeSample> samples=new ArrayList<AimChangeSample>();
 public InMemoryAimChangeRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("Capacity must be positive");this.capacity=capacity;}
 @Override public synchronized boolean add(AimChangeSample sample){if(sample==null)return false;while(samples.size()>=capacity)samples.remove(0);samples.add(sample);return true;}
 @Override public synchronized List<AimChangeSample> snapshot(){return Collections.unmodifiableList(new ArrayList<AimChangeSample>(samples));}
 @Override public synchronized int size(){return samples.size();}
 @Override public synchronized void clear(){samples.clear();}
}