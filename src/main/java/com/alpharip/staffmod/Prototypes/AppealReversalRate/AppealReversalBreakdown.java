package com.alpharip.staffmod.Prototypes.AppealReversalRate;

public final class AppealReversalBreakdown {
 private final String category;private final AppealReversalStatistics statistics;
 public AppealReversalBreakdown(String c,AppealReversalStatistics s){category=c;statistics=s;}
 public String getCategory(){return category;}public AppealReversalStatistics getStatistics(){return statistics;}
}