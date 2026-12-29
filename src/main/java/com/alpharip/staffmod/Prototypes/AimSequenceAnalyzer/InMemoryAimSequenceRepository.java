package com.alpharip.staffmod.aimsequenceanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Synchronized bounded process-local storage. */
public final class InMemoryAimSequenceRepository implements AimSequenceRepository {
 private final List<AimSequencePoint> points=new ArrayList<AimSequencePoint>(); private final int capacity;
 public InMemoryAimSequenceRepository(int capacity){if(capacity<1)throw new IllegalArgumentException("Capacity must be positive");this.capacity=capacity;}
 public synchronized boolean add(AimSequencePoint point,int maximum){if(point==null||maximum<1)return false;int limit=Math.min(capacity,maximum);while(points.size()>=limit)points.remove(0);points.add(point);return true;}
 public synchronized List<AimSequencePoint> snapshot(){return Collections.unmodifiableList(new ArrayList<AimSequencePoint>(points));}
 public synchronized int size(){return points.size();} public synchronized void clear(){points.clear();}
}