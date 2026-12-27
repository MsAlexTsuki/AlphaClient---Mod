package com.alpharip.staffmod.Prototypes.AppealAssignment;

import java.util.*;
public final class InMemoryAppealAssignmentRepository implements AppealAssignmentRepository {
 private final Map<String,AppealAssignmentEntry> entries=new LinkedHashMap<String,AppealAssignmentEntry>();
 public synchronized boolean save(AppealAssignmentEntry e){if(e==null||entries.containsKey(e.getAssignmentId()))return false;entries.put(e.getAssignmentId(),e);return true;}
 public synchronized AppealAssignmentEntry findById(String id){return entries.get(id);}
 public synchronized List<AppealAssignmentEntry> findByAppeal(String id){List<AppealAssignmentEntry> out=new ArrayList<AppealAssignmentEntry>();for(AppealAssignmentEntry e:entries.values())if(e.getAppealId().equals(id))out.add(e);return Collections.unmodifiableList(out);}
 public synchronized List<AppealAssignmentEntry> findActiveByStaff(String id){List<AppealAssignmentEntry> out=new ArrayList<AppealAssignmentEntry>();for(AppealAssignmentEntry e:entries.values())if(e.getStaffId().equals(id)&&e.getStatus()==AppealAssignmentStatus.ACTIVE)out.add(e);return Collections.unmodifiableList(out);}
 public synchronized List<AppealAssignmentEntry> findAll(){return Collections.unmodifiableList(new ArrayList<AppealAssignmentEntry>(entries.values()));}
 public synchronized boolean update(AppealAssignmentEntry e){if(e==null||!entries.containsKey(e.getAssignmentId()))return false;entries.put(e.getAssignmentId(),e);return true;}
}
