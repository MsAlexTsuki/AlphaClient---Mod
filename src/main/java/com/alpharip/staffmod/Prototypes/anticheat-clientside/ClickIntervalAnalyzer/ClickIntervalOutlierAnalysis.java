package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
public final class ClickIntervalOutlierAnalysis {
 private final double lowerFence,upperFence; private final List<ClickIntervalOutlier> outliers;
 public ClickIntervalOutlierAnalysis(double lower,double upper,List<ClickIntervalOutlier> outliers){this.lowerFence=lower;this.upperFence=upper;this.outliers=Collections.unmodifiableList(new ArrayList<ClickIntervalOutlier>(outliers));}
 public double getLowerFenceMillis(){return lowerFence;} public double getUpperFenceMillis(){return upperFence;} public List<ClickIntervalOutlier> getOutliers(){return outliers;}
}