package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ArmorComparisonSnapshot {
    private final List<ArmorComparisonResult> history;
    public ArmorComparisonSnapshot(List<ArmorComparisonResult> entries){history=Collections.unmodifiableList(new ArrayList<ArmorComparisonResult>(entries));}
    public List<ArmorComparisonResult> getHistory(){return history;}
    public int getCount(){return history.size();}
}