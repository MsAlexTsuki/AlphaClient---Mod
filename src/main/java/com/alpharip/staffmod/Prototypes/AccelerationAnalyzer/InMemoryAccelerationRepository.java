package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
import java.util.*;
/** Synchronized process-local sample and anomaly storage. */
public final class InMemoryAccelerationRepository implements AccelerationRepository {
 private final List<AccelerationSample> samples=new ArrayList<AccelerationSample>();private final List<AccelerationAnomaly> anomalies=new ArrayList<AccelerationAnomaly>();
 public synchronized boolean add(AccelerationSample s){if(s==null)return false;samples.add(s);return true;}
 public synchronized List<AccelerationSample> all(){return Collections.unmodifiableList(new ArrayList<AccelerationSample>(samples));}
 public synchronized List<AccelerationAnomaly> anomalies(){return Collections.unmodifiableList(new ArrayList<AccelerationAnomaly>(anomalies));}
 public synchronized boolean addAnomaly(AccelerationAnomaly a){if(a==null)return false;anomalies.add(a);return true;}
 public synchronized void clear(){samples.clear();anomalies.clear();}
}
