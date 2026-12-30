package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Compatibility facade preserving the original raw non-negative sample collector. Raw samples are never reinterpreted as timestamps. */
public class ClickRhythmAnalyzer {
 private final List<Long> samples=new ArrayList<Long>();
 public synchronized void record(long sample){if(sample>=0L)samples.add(Long.valueOf(sample));}
 public synchronized int getCount(){return samples.size();}
 public synchronized List<Long> getSamples(){return Collections.unmodifiableList(new ArrayList<Long>(samples));}
 public synchronized double getAverage(){if(samples.isEmpty())return 0.0D;double sum=0;for(Long v:samples)sum+=v.longValue();return sum/samples.size();}
 public synchronized void clear(){samples.clear();}
 public RhythmResult analyzeTimestamps(String id,List<Long> timestamps,long captured,long analyzed,RhythmSettings settings){return new RhythmService(settings).analyze(new RhythmSession(id,timestamps,captured),analyzed);}
}
