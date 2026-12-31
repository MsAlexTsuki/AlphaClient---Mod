package com.alpharip.staffmod.Prototypes.anticheat_clientside.SpeedAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validated result for a sequence of position samples. */
public final class SpeedAnalysisResult {
 private final SpeedValidation validation;private final List<SpeedMeasurement> measurements;private final SpeedStatistics statistics;
 public SpeedAnalysisResult(SpeedValidation v,List<SpeedMeasurement> m){validation=v;measurements=Collections.unmodifiableList(new ArrayList<SpeedMeasurement>(m));statistics=new SpeedStatistics(measurements);}
 public SpeedValidation getValidation(){return validation;}public List<SpeedMeasurement> getMeasurements(){return measurements;}public SpeedStatistics getStatistics(){return statistics;}
}