package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class RotationAnalysisResult {
 private final RotationValidationResult validation;private final List<RotationSample> samples;private final List<RotationAssessment> assessments;private final RotationStatistics statistics;private final int overLimitCount;
 public RotationAnalysisResult(RotationValidationResult v,List<RotationSample>s,List<RotationAssessment>a,RotationStatistics st,int over){validation=v;samples=Collections.unmodifiableList(new ArrayList<RotationSample>(s));assessments=Collections.unmodifiableList(new ArrayList<RotationAssessment>(a));statistics=st;overLimitCount=over;}
 public RotationValidationResult getValidation(){return validation;}public List<RotationSample> getSamples(){return samples;}public List<RotationAssessment> getAssessments(){return assessments;}public RotationStatistics getStatistics(){return statistics;}public int getOverLimitCount(){return overLimitCount;}
}