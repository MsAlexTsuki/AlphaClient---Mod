package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Selects matching records without modifying the source snapshot. */
public final class InventoryInteractionFilter {
    public List<InventoryInteractionAnalyzer.Action> filter(InventoryInteractionSnapshot snapshot,
                                                             InventoryInteractionQuery query) {
        if (snapshot==null) return Collections.emptyList();
        List<InventoryInteractionAnalyzer.Action> selected=new ArrayList<InventoryInteractionAnalyzer.Action>();
        for (InventoryInteractionAnalyzer.Action a:snapshot.getActions()) {
            if (a==null) continue;
            if (query!=null) {
                if (query.getActionType()!=null && !query.getActionType().equals(a.getActionType())) continue;
                if (query.getSlot()!=null && query.getSlot().intValue()!=a.getSlot()) continue;
                if (query.getFromMillis()!=null && a.getTimestampMillis()<query.getFromMillis().longValue()) continue;
                if (query.getToMillis()!=null && a.getTimestampMillis()>query.getToMillis().longValue()) continue;
            }
            selected.add(a);
        }
        return Collections.unmodifiableList(selected);
    }
}
