package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
import java.util.List;
public interface AccelerationRepository {
 boolean add(AccelerationSample sample);List<AccelerationSample> all();List<AccelerationAnomaly> anomalies();
 boolean addAnomaly(AccelerationAnomaly anomaly);void clear();
}
