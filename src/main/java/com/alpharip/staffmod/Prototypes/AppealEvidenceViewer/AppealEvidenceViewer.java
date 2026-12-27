package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
import java.util.*;
/** Compatibility facade retaining the original string-record and enabled-state API. */
public final class AppealEvidenceViewer {
 private final List<String> records=new ArrayList<String>();private final EvidenceService service;
 public AppealEvidenceViewer(){EvidenceSettings s=new EvidenceSettings();service=new EvidenceService(new InMemoryEvidenceRepository(),null,new EvidenceValidator(),s,new EvidenceClock());}
 public AppealEvidenceViewer(EvidenceService service){if(service==null)throw new IllegalArgumentException("Evidence service required");this.service=service;}
 public synchronized void addRecord(String record){if(record!=null&&!record.trim().isEmpty())records.add(record);}
 public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public synchronized boolean isEnabled(){return service.getSettings().isEnabled();}public synchronized void setEnabled(boolean enabled){service.getSettings().setEnabled(enabled);}
 /** Clears only legacy free-form records. Structured evidence and its audit history are retained. */
 public synchronized void clear(){records.clear();}
 public EvidenceService getService(){return service;}
}