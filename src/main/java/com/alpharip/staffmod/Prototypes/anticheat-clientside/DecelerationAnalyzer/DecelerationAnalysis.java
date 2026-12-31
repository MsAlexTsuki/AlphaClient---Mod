package com.alpharip.staffmod.prototypes.anticheatclientside.decelerationanalyzer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable output of the discrete sequence analysis. */
public final class DecelerationAnalysis {
 private final DecelerationValidation validation; private final List<DecelerationSample> samples; private final List<DecelerationStep> steps; private final DecelerationStatistics statistics; private final DecelerationTrend trend;
 public DecelerationAnalysis(DecelerationValidation validation,List<DecelerationSample> samples,List<DecelerationStep> steps,DecelerationStatistics statistics,DecelerationTrend trend){
  this.validation=validation;this.samples=Collections.unmodifiableList(new ArrayList<DecelerationSample>(samples==null?Collections.<DecelerationSample>emptyList():samples));this.steps=Collections.unmodifiableList(new ArrayList<DecelerationStep>(steps==null?Collections.<DecelerationStep>emptyList():steps));this.statistics=statistics;this.trend=trend;
 }
 public DecelerationValidation getValidation(){return validation;} public List<DecelerationSample> getSamples(){return samples;} public List<DecelerationStep> getSteps(){return steps;} public DecelerationStatistics getStatistics(){return statistics;} public DecelerationTrend getTrend(){return trend;} public boolean isValid(){return validation!=null&&validation.isValid();}
}
