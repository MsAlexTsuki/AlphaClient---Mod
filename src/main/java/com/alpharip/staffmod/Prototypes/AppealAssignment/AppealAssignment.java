package com.alpharip.staffmod.Prototypes.AppealAssignment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Compatibility facade for the original appeal-assignment idea. */
public final class AppealAssignment {
 private final List<String> records=new ArrayList<String>();
 private boolean enabled=true;
 private final AppealAssignmentService service;
 public AppealAssignment(){this(new AppealAssignmentService(new InMemoryAppealAssignmentRepository(),new AppealAssignmentValidator(),new AppealAssignmentSettings(),null,new AppealAssignmentClock()));}
 public AppealAssignment(AppealAssignmentService service){if(service==null)throw new IllegalArgumentException("service required");this.service=service;}
 public synchronized void addRecord(String record){if(record!=null&&!record.trim().isEmpty())records.add(record);}
 public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public synchronized boolean isEnabled(){return enabled;}
 public synchronized void setEnabled(boolean enabled){this.enabled=enabled;}
 public synchronized void clear(){records.clear();}
 public AppealAssignmentService getService(){return service;}
}
