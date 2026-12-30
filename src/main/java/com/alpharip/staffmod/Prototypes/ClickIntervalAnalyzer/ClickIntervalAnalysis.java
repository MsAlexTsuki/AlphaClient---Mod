package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
public final class ClickIntervalAnalysis {
 private final String sessionId; private final int timestampCount; private final long totalElapsedMillis,analyzedAtMillis;
 private final List<ClickIntervalSample> intervals; private final ClickIntervalStatistics statistics; private final ClickIntervalQuantiles quantiles;
 private final ClickIntervalHistogram histogram; private final ClickIntervalOutlierAnalysis outliers; private final List<ClickIntervalWindow> windows; private final ClickIntervalTrend trend;
 public ClickIntervalAnalysis(String id,int timestampCount,long elapsed,long analyzedAt,List<ClickIntervalSample> intervals,ClickIntervalStatistics statistics,ClickIntervalQuantiles quantiles,ClickIntervalHistogram histogram,ClickIntervalOutlierAnalysis outliers,List<ClickIntervalWindow> windows,ClickIntervalTrend trend){
  this.sessionId=id;this.timestampCount=timestampCount;this.totalElapsedMillis=elapsed;this.analyzedAtMillis=analyzedAt;this.intervals=Collections.unmodifiableList(new ArrayList<ClickIntervalSample>(intervals));this.statistics=statistics;this.quantiles=quantiles;this.histogram=histogram;this.outliers=outliers;this.windows=Collections.unmodifiableList(new ArrayList<ClickIntervalWindow>(windows));this.trend=trend;
 }
 public String getSessionId(){return sessionId;} public int getTimestampCount(){return timestampCount;} public int getIntervalCount(){return intervals.size();} public long getTotalElapsedMillis(){return totalElapsedMillis;} public long getAnalyzedAtMillis(){return analyzedAtMillis;}
 public List<ClickIntervalSample> getIntervals(){return intervals;} public ClickIntervalStatistics getStatistics(){return statistics;} public ClickIntervalQuantiles getQuantiles(){return quantiles;} public ClickIntervalHistogram getHistogram(){return histogram;} public ClickIntervalOutlierAnalysis getOutliers(){return outliers;} public List<ClickIntervalWindow> getWindows(){return windows;} public ClickIntervalTrend getTrend(){return trend;}
}