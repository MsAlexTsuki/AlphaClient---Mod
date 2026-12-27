package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable ordered history for one appeal. */
public final class AppealDecisionHistory {
    private final String appealId; private final List<AppealDecisionEntry> entries;
    public AppealDecisionHistory(String appealId,List<AppealDecisionEntry> entries){
        if(appealId==null||appealId.trim().isEmpty())throw new IllegalArgumentException("Appeal ID required");
        this.appealId=appealId.trim();this.entries=Collections.unmodifiableList(new ArrayList<AppealDecisionEntry>(entries==null?Collections.<AppealDecisionEntry>emptyList():entries));
    }
    public String getAppealId(){return appealId;}
    public List<AppealDecisionEntry> getEntries(){return entries;}
    public AppealDecisionEntry getLatest(){return entries.isEmpty()?null:entries.get(0);}
    public int size(){return entries.size();}
}
