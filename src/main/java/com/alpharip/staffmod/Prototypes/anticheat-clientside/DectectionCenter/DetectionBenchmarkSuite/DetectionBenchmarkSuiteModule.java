package com.alpharip.staffmod.detectioncenter.benchmarksuite;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionBenchmarkSuiteModule extends DetectionCenterModule {
 private final DetectionBenchmarkSuiteValidator validator=new DetectionBenchmarkSuiteValidator();
 private final BenchmarkSuiteService service=new BenchmarkSuiteService();
 private final BenchmarkSuiteEngine engine=new BenchmarkSuiteEngine();
 public DetectionBenchmarkSuiteModule(DetectionCenterBus bus){super("DetectionBenchmarkSuite","performance",bus);}
 public BenchmarkSuiteService getService(){return service;}
 public BenchmarkSuiteEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}