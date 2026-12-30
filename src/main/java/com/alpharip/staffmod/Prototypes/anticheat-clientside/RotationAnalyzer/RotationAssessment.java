package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
public final class RotationAssessment {
 private final RotationSample sample;private final boolean exceedsLimit;
 public RotationAssessment(RotationSample sample,double limit){this.sample=sample;exceedsLimit=sample.getMagnitude()>limit;}
 public RotationSample getSample(){return sample;}public boolean exceedsLimit(){return exceedsLimit;}
}