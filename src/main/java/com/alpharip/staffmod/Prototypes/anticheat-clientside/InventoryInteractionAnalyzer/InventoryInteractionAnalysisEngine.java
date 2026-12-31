package com.alpharip.staffmod.staffops.ideas;

import java.util.LinkedHashMap;
import java.util.Map;

/** Calculates descriptive inventory-action counts while retaining source order. */
public final class InventoryInteractionAnalysisEngine {
    public InventoryInteractionStatistics analyze(InventoryInteractionSnapshot snapshot) {
        if (snapshot == null || snapshot.isEmpty()) return null;
        Map<String,Integer> types=new LinkedHashMap<String,Integer>();
        Map<String,Integer> slots=new LinkedHashMap<String,Integer>();
        int blankTypes=0, blankDescriptions=0, outOfOrder=0, repeated=0;
        long first=0L,last=0L,min=Long.MAX_VALUE,max=Long.MIN_VALUE;
        InventoryInteractionAnalyzer.Action previous=null;
        for (int i=0;i<snapshot.getActions().size();i++) {
            InventoryInteractionAnalyzer.Action a=snapshot.getActions().get(i);
            if (a==null) continue;
            if (i==0) first=a.getTimestampMillis();
            last=a.getTimestampMillis();
            min=Math.min(min,a.getTimestampMillis()); max=Math.max(max,a.getTimestampMillis());
            String type=a.getActionType();
            if (type==null || type.trim().isEmpty()) blankTypes++;
            else increment(types,type);
            increment(slots,String.valueOf(a.getSlot()));
            if (a.getItemDescription()==null || a.getItemDescription().trim().isEmpty()) blankDescriptions++;
            if (previous!=null) {
                if (a.getTimestampMillis()<previous.getTimestampMillis()) outOfOrder++;
                if (same(previous,a)) repeated++;
            }
            previous=a;
        }
        return new InventoryInteractionStatistics(snapshot.size(),types.size(),slots.size(),blankTypes,
                blankDescriptions,outOfOrder,repeated,first,last,min,max,types,slots);
    }
    private static void increment(Map<String,Integer> map,String key) {
        Integer old=map.get(key); map.put(key,old==null?1:old+1);
    }
    private static boolean same(InventoryInteractionAnalyzer.Action a,InventoryInteractionAnalyzer.Action b) {
        return a.getTimestampMillis()==b.getTimestampMillis() && a.getSlot()==b.getSlot()
                && equal(a.getActionType(),b.getActionType()) && equal(a.getItemDescription(),b.getItemDescription());
    }
    private static boolean equal(Object a,Object b){return a==null?b==null:a.equals(b);}
}
