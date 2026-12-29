package com.alpharip.staffmod.autotip;

import java.util.*;
public final class InMemoryAutoTipHistory implements AutoTipHistory {
 private final Map<String,Long> attempts=new LinkedHashMap<String,Long>();
 public synchronized long getLastAttemptMillis(String id){Long v=attempts.get(id);return v==null?-1L:v.longValue();}
 public synchronized void record(AutoTipExecution e){if(e!=null)attempts.put(e.getRuleId(),e.getAttemptedAtMillis());}
 public synchronized Map<String,Long> snapshot(){return Collections.unmodifiableMap(new LinkedHashMap<String,Long>(attempts));}
}
