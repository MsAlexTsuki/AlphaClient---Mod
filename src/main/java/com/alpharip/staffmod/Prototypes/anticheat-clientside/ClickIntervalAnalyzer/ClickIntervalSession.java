package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Explicit caller-supplied click timestamps, expressed in milliseconds. */
public final class ClickIntervalSession {
 private final String id; private final List<Long> timestamps; private final long capturedAtMillis;
 public ClickIntervalSession(String id,List<Long> timestamps,long capturedAtMillis){this.id=id;this.timestamps=timestamps==null?null:Collections.unmodifiableList(new ArrayList<Long>(timestamps));this.capturedAtMillis=capturedAtMillis;}
 public String getId(){return id;} public List<Long> getTimestamps(){return timestamps;} public long getCapturedAtMillis(){return capturedAtMillis;}
}