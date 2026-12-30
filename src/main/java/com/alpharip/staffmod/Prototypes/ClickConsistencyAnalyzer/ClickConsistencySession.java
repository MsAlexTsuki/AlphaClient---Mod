package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable session of explicitly supplied click timestamps in milliseconds. */
public final class ClickConsistencySession {
 private final String id; private final List<Long> timestamps; private final long capturedAtMillis;
 public ClickConsistencySession(String id,List<Long> timestamps,long capturedAtMillis){this.id=id==null?"":id.trim();this.timestamps=timestamps==null?Collections.<Long>emptyList():Collections.unmodifiableList(new ArrayList<Long>(timestamps));this.capturedAtMillis=capturedAtMillis;}
 public String getId(){return id;} public List<Long> getTimestamps(){return timestamps;} public long getCapturedAtMillis(){return capturedAtMillis;}
}
