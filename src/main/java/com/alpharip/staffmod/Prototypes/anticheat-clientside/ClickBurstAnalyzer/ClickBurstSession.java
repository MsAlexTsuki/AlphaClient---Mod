package com.alpharip.staffmod.clickburstanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable ordered timestamps explicitly supplied by a caller, in milliseconds. */
public final class ClickBurstSession {
 private final String id; private final List<Long> timestamps; private final long capturedAtMillis;
 public ClickBurstSession(String id,List<Long> times,long captured){this.id=id==null?"":id.trim();timestamps=times==null?Collections.<Long>emptyList():Collections.unmodifiableList(new ArrayList<Long>(times));capturedAtMillis=captured;}
 public String getId(){return id;} public List<Long> getTimestamps(){return timestamps;} public long getCapturedAtMillis(){return capturedAtMillis;}
}
