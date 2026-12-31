package com.alpharip.staffmod.behavioranomalydetector;
import java.util.Collections;import java.util.LinkedHashMap;import java.util.Map;
/** Backward-compatible facade retaining the original expected-range API. */
public class BehaviorAnomalyDetector {
 public static final class Range {public final double minimum,maximum;public Range(double a,double b){minimum=Math.min(a,b);maximum=Math.max(a,b);}public boolean contains(double v){return v>=minimum&&v<=maximum;}}
 private final Map<String,Range> expectedRanges=new LinkedHashMap<String,Range>();
 public void setExpectedRange(String metric,double minimum,double maximum){if(metric!=null&&!metric.trim().isEmpty())expectedRanges.put(metric,new Range(minimum,maximum));}
 public boolean isOutsideExpectedRange(String metric,double value){Range r=expectedRanges.get(metric);return r!=null&&!r.contains(value);}
 public Map<String,Range> getExpectedRanges(){return Collections.unmodifiableMap(new LinkedHashMap<String,Range>(expectedRanges));}
 public void clear(){expectedRanges.clear();}
 public AnomalyAnalysisResult analyze(AnomalyObservationBatch batch,AnomalyDetectorSettings settings){return new AnomalyAnalysisService().analyze(batch,settings);}
}