package com.alpharip.staffmod.autoclickpatterndetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable result of the interval analysis stage. */
public final class ClickPatternAnalysis{
 private final List<Long> intervals;private final List<ClickBurst> bursts;private final ClickPatternStatistics statistics;private final ClickPatternClassification classification;
 public ClickPatternAnalysis(List<Long> i,List<ClickBurst>b,ClickPatternStatistics s,ClickPatternClassification c){intervals=Collections.unmodifiableList(new ArrayList<Long>(i));bursts=Collections.unmodifiableList(new ArrayList<ClickBurst>(b));statistics=s;classification=c;}
 public List<Long> getIntervals(){return intervals;}public List<ClickBurst> getBursts(){return bursts;}public ClickPatternStatistics getStatistics(){return statistics;}public ClickPatternClassification getClassification(){return classification;}
}