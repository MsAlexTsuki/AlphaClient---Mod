package com.alpharip.staffmod.chattriage;
import java.util.EnumMap;
import java.util.Map;
public final class TriageStatistics {
    private final Map<TriageLane,Integer> counts;
    public TriageStatistics(Map<TriageLane,Integer> counts) {
        this.counts=new EnumMap<TriageLane,Integer>(counts);
    }
    public int getCount(TriageLane lane) {
        Integer value=counts.get(lane);
        return value==null?0:value;
    }
    public Map<TriageLane,Integer> getCounts() {
        return new EnumMap<TriageLane,Integer>(counts);
    }
}
