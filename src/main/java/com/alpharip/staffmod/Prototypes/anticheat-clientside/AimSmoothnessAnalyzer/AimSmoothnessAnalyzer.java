package com.alpharip.staffmod.aimsmoothnessanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Compatibility facade for caller-supplied scalar observations. */
public class AimSmoothnessAnalyzer {
 private final List<Double> values=new ArrayList<Double>(); private final AimSmoothnessService service=new AimSmoothnessService();
 public synchronized void record(double v){if(Double.isNaN(v)||Double.isInfinite(v))return;values.add(v);service.record(v);}
 public synchronized int size(){return values.size();}
 public synchronized List<Double> snapshot(){return Collections.unmodifiableList(new ArrayList<Double>(values));}
 public synchronized double mean(){if(values.isEmpty())return 0.0D;double s=0;for(Double v:values)s+=v;return s/values.size();}
 public synchronized void reset(){values.clear();service.reset();}
 public synchronized AimSmoothnessAnalysis analyze(){return service.analyze();}
}