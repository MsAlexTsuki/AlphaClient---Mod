package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Anonymous feedback facade preserving the original enabled and string-record API. */
public final class AnonymousStaffFeedback {
 private boolean enabled=true;
 private final List<String> records=new ArrayList<String>();
 private final AnonymousFeedbackService service;
 public AnonymousStaffFeedback(){this(new AnonymousFeedbackService(new InMemoryAnonymousFeedbackRepository(),new AnonymousFeedbackValidator(),new AnonymousFeedbackSettings(),new AnonymousFeedbackClock(),null));}
 public AnonymousStaffFeedback(AnonymousFeedbackService service){if(service==null)throw new IllegalArgumentException("service required");this.service=service;}
 public synchronized boolean isEnabled(){return enabled;}
 public synchronized void setEnabled(boolean enabled){this.enabled=enabled;}
 public synchronized void addRecord(String record){if(record!=null&&!record.trim().isEmpty())records.add(record);}
 public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public synchronized void clearRecords(){records.clear();}
 public AnonymousFeedbackService getService(){return service;}
}
