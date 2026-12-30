package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Immutable session with caller-supplied click timestamps in milliseconds. */
public final class RhythmSession {
 private final String id;private final List<Long> timestamps;private final long capturedAtMillis;
 public RhythmSession(String id,List<Long> timestamps,long captured){this.id=id;this.timestamps=timestamps==null?null:Collections.unmodifiableList(new ArrayList<Long>(timestamps));capturedAtMillis=captured;}
 public String getId(){return id;} public List<Long> getTimestamps(){return timestamps;} public long getCapturedAtMillis(){return capturedAtMillis;}
}
