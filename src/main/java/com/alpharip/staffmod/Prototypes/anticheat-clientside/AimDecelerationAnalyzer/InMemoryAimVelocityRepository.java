package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Synchronized bounded in-memory storage; oldest samples are evicted first. */
public final class InMemoryAimVelocityRepository implements AimVelocityRepository {
 private final int capacity; private final List<AimVelocitySample> samples=new ArrayList<AimVelocitySample>();
 public InMemoryAimVelocityRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("Capacity must be positive");this.capacity=capacity;}
 @Override public synchronized boolean add(AimVelocitySample s){if(s==null)return false;while(samples.size()>=capacity)samples.remove(0);samples.add(s);return true;}
 @Override public synchronized List<AimVelocitySample> snapshot(){return Collections.unmodifiableList(new ArrayList<AimVelocitySample>(samples));}
 @Override public synchronized int size(){return samples.size();}
 @Override public synchronized void clear(){samples.clear();}
}