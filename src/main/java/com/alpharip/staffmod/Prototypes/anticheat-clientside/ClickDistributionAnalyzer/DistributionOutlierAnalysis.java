package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable Tukey-fence result; statistical flags are not invalid-data verdicts. */
public final class DistributionOutlierAnalysis {private final double lower,upper;private final List<DistributionOutlier>items;public DistributionOutlierAnalysis(double l,double u,List<DistributionOutlier>o){lower=l;upper=u;items=Collections.unmodifiableList(new ArrayList<DistributionOutlier>(o));}public double getLowerFence(){return lower;}public double getUpperFence(){return upper;}public List<DistributionOutlier>getOutliers(){return items;}}
