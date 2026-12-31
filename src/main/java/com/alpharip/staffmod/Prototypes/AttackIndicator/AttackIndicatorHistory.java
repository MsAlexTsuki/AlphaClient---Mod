package com.alpharip.staffmod.prototypes.attackindicator;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class AttackIndicatorHistory {
 private final int limit;private final List<AttackIndicatorSnapshot> entries=new ArrayList<AttackIndicatorSnapshot>();
 public AttackIndicatorHistory(int limit){if(limit<1)throw new IllegalArgumentException("positive limit required");this.limit=limit;}
 public synchronized void record(AttackIndicatorSnapshot s){if(s==null||!s.isValid())return;entries.add(s);while(entries.size()>limit)entries.remove(0);}
 public synchronized List<AttackIndicatorSnapshot> snapshot(){return Collections.unmodifiableList(new ArrayList<AttackIndicatorSnapshot>(entries));}
 public synchronized void clear(){entries.clear();}
}