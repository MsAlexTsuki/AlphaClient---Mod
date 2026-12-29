package com.alpharip.staffmod.aimsmoothnessanalyzer; import java.util.*;
public final class InMemoryAimSmoothnessRepository implements AimSmoothnessRepository {
 private final int limit;private final List<AimSmoothnessSample> data=new ArrayList<AimSmoothnessSample>();
 public InMemoryAimSmoothnessRepository(int l){limit=Math.max(2,l);}
 public synchronized boolean add(AimSmoothnessSample s){if(s==null)return false;data.add(s);while(data.size()>limit)data.remove(0);return true;}
 public synchronized List<AimSmoothnessSample> snapshot(){return Collections.unmodifiableList(new ArrayList<AimSmoothnessSample>(data));}
 public synchronized void clear(){data.clear();}public synchronized int size(){return data.size();}}