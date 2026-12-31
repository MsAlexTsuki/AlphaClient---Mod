package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Compatibility facade preserving the original record, size, snapshot, mean, and reset API.
 * Each accepted legacy value is also forwarded to the structured service. */
public final class AimChangeAnalyzer {
 private final List<Double> values=new ArrayList<Double>();
 private final AimChangeService service=new AimChangeService(new AimChangeSettings(),new SystemAimChangeClock());
 public synchronized void record(double value){if(Double.isNaN(value)||Double.isInfinite(value))return;values.add(value);service.record("legacy",value);}
 public synchronized int size(){return values.size();}
 public synchronized List<Double> snapshot(){return Collections.unmodifiableList(new ArrayList<Double>(values));}
 public synchronized double mean(){if(values.isEmpty())return 0.0D;double sum=0;for(Double v:values)sum+=v;return sum/values.size();}
 public synchronized void reset(){values.clear();service.reset();}
 public AimChangeService getService(){return service;}
}