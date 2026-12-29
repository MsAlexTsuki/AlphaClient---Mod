package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ArmorComparisonHistory {
    private final int limit;private final List<ArmorComparisonResult> entries=new ArrayList<ArmorComparisonResult>();
    public ArmorComparisonHistory(int limit){if(limit<1)throw new IllegalArgumentException("limit must be positive");this.limit=limit;}
    public synchronized void add(ArmorComparisonResult r){if(r==null)return;entries.add(r);while(entries.size()>limit)entries.remove(0);}
    public synchronized List<ArmorComparisonResult> snapshot(){return Collections.unmodifiableList(new ArrayList<ArmorComparisonResult>(entries));}
    public synchronized void clear(){entries.clear();}
}