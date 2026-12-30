package com.alpharip.staffmod.aimsmoothnessanalyzer; import java.util.List;
public final class AimSmoothnessAnalyzerEngine {private final AimSmoothnessCalculator calculator=new AimSmoothnessCalculator();
 public AimSmoothnessAssessment assess(List<AimSmoothnessSample> s,AimSmoothnessSettings settings){AimSmoothnessMetrics m=calculator.calculate(s);
 AimSmoothnessClassification c=m.getCount()<3?AimSmoothnessClassification.INSUFFICIENT_DATA:(m.getMeanAbsSecondDifference()<=settings.getTolerance()?AimSmoothnessClassification.STEADY:AimSmoothnessClassification.VARIABLE);
 return new AimSmoothnessAssessment(c,m);}}