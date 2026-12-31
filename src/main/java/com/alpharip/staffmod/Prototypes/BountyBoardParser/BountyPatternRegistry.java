package com.alpharip.staffmod.prototypes.bountyboard;
import java.util.*;
/** Thread-safe registry with deterministic priority ordering. */
public final class BountyPatternRegistry {
 private final Map<String,BountyPattern> patterns=new LinkedHashMap<String,BountyPattern>();
 public synchronized void put(BountyPattern pattern){if(pattern==null)throw new IllegalArgumentException("Pattern required.");patterns.put(pattern.getId(),pattern);}
 public synchronized boolean remove(String id){return patterns.remove(id)!=null;}
 public synchronized List<BountyPattern> snapshot(){List<BountyPattern> out=new ArrayList<BountyPattern>(patterns.values());Collections.sort(out,new Comparator<BountyPattern>(){public int compare(BountyPattern a,BountyPattern b){int n=Integer.compare(b.getPriority(),a.getPriority());return n==0?a.getId().compareTo(b.getId()):n;}});return Collections.unmodifiableList(out);}
}