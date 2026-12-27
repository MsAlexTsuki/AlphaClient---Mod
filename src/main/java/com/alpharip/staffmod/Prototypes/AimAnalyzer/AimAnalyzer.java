package com.alpharip.staffmod.Prototypes.AimAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Compatibility facade preserving the original nested Sample, add, getSamples, and clear API.
 * The structured service is an additional, separate data path. */
public final class AimAnalyzer {
 public static final class Sample {
  private final long timestampMillis; private final float yaw,pitch;
  public Sample(long timestampMillis,float yaw,float pitch){this.timestampMillis=timestampMillis;this.yaw=yaw;this.pitch=pitch;}
  public long getTimestampMillis(){return timestampMillis;} public float getYaw(){return yaw;} public float getPitch(){return pitch;}
 }
 private final List<Sample> samples=new ArrayList<Sample>();
 private final AimAnalyzerService service=new AimAnalyzerService(new InMemoryAimRepository(4096),new AimAnalysisSettings(),new SystemAimClock());
 public synchronized void add(Sample sample){if(sample!=null)samples.add(sample);}
 public synchronized List<Sample> getSamples(){return Collections.unmodifiableList(new ArrayList<Sample>(samples));}
 public synchronized void clear(){samples.clear();service.clear();}
 public AimAnalyzerService getService(){return service;}
}