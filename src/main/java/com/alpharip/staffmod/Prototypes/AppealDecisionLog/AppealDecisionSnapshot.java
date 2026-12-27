package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
import java.util.EnumMap;
import java.util.Map;
/** Aggregate counts for a future staff-facing history view. */
public final class AppealDecisionSnapshot {
    private final int total; private final Map<AppealDecisionType,Integer> counts;
    public AppealDecisionSnapshot(Iterable<AppealDecisionEntry> entries){
        Map<AppealDecisionType,Integer> values=new EnumMap<AppealDecisionType,Integer>(AppealDecisionType.class);
        int count=0;if(entries!=null)for(AppealDecisionEntry e:entries){if(e!=null){count++;Integer old=values.get(e.getDecision());values.put(e.getDecision(),old==null?1:old+1);}}
        total=count;counts=java.util.Collections.unmodifiableMap(values);
    }
    public int getTotal(){return total;}
    public int getCount(AppealDecisionType type){Integer value=counts.get(type);return value==null?0:value;}
    public Map<AppealDecisionType,Integer> getCounts(){return counts;}
}
