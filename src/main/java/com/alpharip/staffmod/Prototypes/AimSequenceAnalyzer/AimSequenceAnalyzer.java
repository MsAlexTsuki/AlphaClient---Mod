package com.alpharip.staffmod.aimsequenceanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Compatibility facade preserving the original record, size, snapshot, mean, and reset API. */
public final class AimSequenceAnalyzer {
 private final AimSequenceAnalyzerService service;
 public AimSequenceAnalyzer(){this(new AimSequenceAnalyzerService(new InMemoryAimSequenceRepository(10000),new AimSequenceSettings(),new SystemAimSequenceClock()));}
 public AimSequenceAnalyzer(AimSequenceAnalyzerService service){if(service==null)throw new IllegalArgumentException("Service is required");this.service=service;}
 public void record(double value){service.record(value);}
 public int size(){return service.size();}
 public List<Double> snapshot(){List<Double> out=new ArrayList<Double>();for(AimSequencePoint point:service.snapshot())out.add(point.getValue());return Collections.unmodifiableList(out);}
 public double mean(){return service.analyze(null).getStatistics().getMean();}
 public void reset(){service.clear();}
 public AimSequenceAnalyzerService getService(){return service;}
}