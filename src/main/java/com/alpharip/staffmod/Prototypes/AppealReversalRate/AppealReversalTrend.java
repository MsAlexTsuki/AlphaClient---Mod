package com.alpharip.staffmod.Prototypes.AppealReversalRate;

import java.util.*;
public final class AppealReversalTrend {
 private final List<AppealReversalTrendPoint> points;
 public AppealReversalTrend(List<AppealReversalTrendPoint> p){points=Collections.unmodifiableList(new ArrayList<AppealReversalTrendPoint>(p));}
 public List<AppealReversalTrendPoint> getPoints(){return points;}
}