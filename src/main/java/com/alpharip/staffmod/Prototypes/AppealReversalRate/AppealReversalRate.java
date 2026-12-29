package com.alpharip.staffmod.Prototypes.AppealReversalRate;

import java.util.*;
public class AppealReversalRate {
 private boolean enabled=true; private final List<String> records=new ArrayList<String>(); private final AppealReversalService service;
 public AppealReversalRate(){this(new AppealReversalService());}
 public AppealReversalRate(AppealReversalService s){if(s==null)throw new IllegalArgumentException("service required");service=s;}
 public boolean isEnabled(){return enabled;} public void setEnabled(boolean v){enabled=v;}
 public synchronized void addRecord(String r){if(r!=null&&!r.trim().isEmpty())records.add(r);}
 public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public synchronized void clearRecords(){records.clear();} public AppealReversalService getService(){return service;}
}