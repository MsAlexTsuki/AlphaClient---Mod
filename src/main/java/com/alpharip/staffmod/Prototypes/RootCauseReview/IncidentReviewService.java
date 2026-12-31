package com.alpharip.staffmod.prototypes.rootcausereview;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class IncidentReviewService {
    private final Map<String,IncidentRecord> records=new LinkedHashMap<String,IncidentRecord>();
    private final IncidentReviewHistory history=new IncidentReviewHistory(100);
    public synchronized IncidentRecord create(IncidentReviewDraft draft,long now){List<String> errors=IncidentReviewValidator.validate(draft);if(!errors.isEmpty())throw new IllegalArgumentException(join(errors));String id=UUID.randomUUID().toString();IncidentRecord r=new IncidentRecord(id,draft,now);records.put(id,r);history.add("Created: "+r.getTitle());return r;}
    public synchronized IncidentRecord get(String id){return records.get(id);}
    public synchronized List<IncidentRecord> list(){return Collections.unmodifiableList(new ArrayList<IncidentRecord>(records.values()));}
    public synchronized boolean updateAnalysis(String id,String direct,IncidentRootCause root,String impact,long now,String author){IncidentRecord r=require(id);if(root==null)throw new IllegalArgumentException("root cause required");r.setAnalysis(direct,root,impact,now,author);history.add("Updated analysis: "+r.getTitle());return true;}
    public synchronized boolean updatePlans(String id,String corrective,String prevention,long now,String author){IncidentRecord r=require(id);r.setPlans(corrective,prevention,now,author);history.add("Updated action plans: "+r.getTitle());return true;}
    public synchronized boolean addAction(String id,String action,String owner,long now,String author){IncidentRecord r=require(id);String actionId=UUID.randomUUID().toString();r.addAction(new IncidentActionItem(actionId,action,owner,now),now,author);history.add("Added action to: "+r.getTitle());return true;}
    public synchronized boolean updateActionStatus(String id,String actionId,IncidentActionStatus status,long now,String author){IncidentRecord r=require(id);for(IncidentActionItem a:r.getActions())if(a.getId().equals(actionId)){a.setStatus(status);r.touch(now);history.add("Updated action in: "+r.getTitle());return true;}return false;}
    public synchronized boolean setStatus(String id,IncidentStatus status,long now,String author){if(status==null)throw new IllegalArgumentException("status required");IncidentRecord r=require(id);r.setStatus(status,now,author);history.add("Status "+status.getLabel()+": "+r.getTitle());return true;}
    public synchronized IncidentReviewSnapshot snapshot(){return new IncidentReviewSnapshot(list());}
    public synchronized List<String> getHistory(){return history.snapshot();}
    public synchronized String exportPostMortem(String id){return IncidentPostMortemFormatter.format(require(id));}
    public synchronized void clear(){records.clear();history.clear();}
    private IncidentRecord require(String id){IncidentRecord r=records.get(id);if(r==null)throw new IllegalArgumentException("Unknown incident: "+id);return r;}
    private static String join(List<String> errors){StringBuilder b=new StringBuilder();for(String e:errors){if(b.length()>0)b.append("; ");b.append(e);}return b.toString();}
}
