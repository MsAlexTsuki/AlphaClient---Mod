package com.alpharip.staffmod.autoclickpatterndetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Compatibility facade for caller-supplied click timestamps; never issues a cheat verdict. */
public final class AutoClickPatternDetector{
 private final ClickPatternService service;
 public AutoClickPatternDetector(){this(new ClickPatternService());}
 public AutoClickPatternDetector(ClickPatternService service){if(service==null)throw new IllegalArgumentException("service");this.service=service;}
 /** Original behavior is preserved, including input order and skipped null pairs. */
 public List<Long> intervalsMillis(List<Long> timestamps){List<Long> out=new ArrayList<Long>();if(timestamps==null||timestamps.size()<2)return out;for(int i=1;i<timestamps.size();i++){Long a=timestamps.get(i-1),b=timestamps.get(i);if(a!=null&&b!=null)out.add(b-a);}return Collections.unmodifiableList(out);}
 /** Original arithmetic mean behavior is preserved. */
 public double averageIntervalMillis(List<Long> timestamps){List<Long> values=intervalsMillis(timestamps);if(values.isEmpty())return 0.0D;double total=0;for(Long v:values)total+=v;return total/values.size();}
 public ClickPatternResult analyze(List<Long> timestamps,ClickPatternSettings settings){return service.analyze(timestamps,settings);}
 public ClickPatternService getService(){return service;}
}