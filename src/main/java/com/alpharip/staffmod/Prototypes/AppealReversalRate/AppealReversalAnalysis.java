package com.alpharip.staffmod.Prototypes.AppealReversalRate;

import java.util.*;
public final class AppealReversalAnalysis {
 private final AppealReversalStatistics overall;private final List<AppealReversalBreakdown> breakdowns;private final AppealReversalTrend trend;
 public AppealReversalAnalysis(AppealReversalStatistics o,List<AppealReversalBreakdown>b,AppealReversalTrend t){overall=o;breakdowns=Collections.unmodifiableList(new ArrayList<AppealReversalBreakdown>(b));trend=t;}
 public AppealReversalStatistics getOverall(){return overall;}public List<AppealReversalBreakdown> getBreakdowns(){return breakdowns;}public AppealReversalTrend getTrend(){return trend;}
}