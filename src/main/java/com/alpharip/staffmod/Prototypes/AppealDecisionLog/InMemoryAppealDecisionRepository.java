package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized process-local repository. Entries cannot be edited or deleted through this contract. */
public final class InMemoryAppealDecisionRepository implements AppealDecisionRepository {
    private final Map<String,AppealDecisionEntry> entries=new LinkedHashMap<String,AppealDecisionEntry>();
    public synchronized boolean append(AppealDecisionEntry entry) {
        if(entry==null || entries.containsKey(entry.getId())) return false;
        entries.put(entry.getId(),entry); return true;
    }
    public synchronized AppealDecisionEntry findById(String id){return entries.get(id);}
    public synchronized List<AppealDecisionEntry> findByAppeal(String appealId){
        List<AppealDecisionEntry> result=new ArrayList<AppealDecisionEntry>();
        for(AppealDecisionEntry entry:entries.values()) if(entry.getAppealId().equals(appealId)) result.add(entry);
        return Collections.unmodifiableList(result);
    }
    public synchronized List<AppealDecisionEntry> findAll(){
        return Collections.unmodifiableList(new ArrayList<AppealDecisionEntry>(entries.values()));
    }
}
