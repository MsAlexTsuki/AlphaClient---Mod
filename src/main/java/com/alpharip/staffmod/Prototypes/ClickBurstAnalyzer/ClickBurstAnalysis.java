package com.alpharip.staffmod.clickburstanalyzer;

/** Complete descriptive analysis for one validated session. */
public final class ClickBurstAnalysis {
 private final String id; private final ClickBurstStatistics statistics; private final ClickBurstIntervalStatistics intervals; private final ClickBurstDetection detection; private final ClickBurstDistribution distribution;
 public ClickBurstAnalysis(String id,ClickBurstStatistics s,ClickBurstIntervalStatistics i,ClickBurstDetection d,ClickBurstDistribution dist){this.id=id;statistics=s;intervals=i;detection=d;distribution=dist;}
 public String getSessionId(){return id;} public ClickBurstStatistics getStatistics(){return statistics;} public ClickBurstIntervalStatistics getIntervals(){return intervals;} public ClickBurstDetection getDetection(){return detection;} public ClickBurstDistribution getDistribution(){return distribution;}
}
