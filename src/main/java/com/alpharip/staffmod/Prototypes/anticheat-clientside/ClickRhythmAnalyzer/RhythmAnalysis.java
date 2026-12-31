package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Complete immutable result for one supplied timestamp session. */
public final class RhythmAnalysis {
 private final String sessionId;private final int timestampCount;private final long elapsedMillis,analyzedAtMillis;private final List<RhythmInterval> intervals;
 private final RhythmStatistics statistics;private final RhythmQuantiles quantiles;private final RhythmHistogram histogram;private final RhythmPatternSummary pattern;private final List<RhythmWindow> windows;private final RhythmTrend trend;
 public RhythmAnalysis(String id,int timestamps,long elapsed,long analyzed,List<RhythmInterval> intervals,RhythmStatistics stats,RhythmQuantiles q,RhythmHistogram h,RhythmPatternSummary p,List<RhythmWindow> w,RhythmTrend t){
 sessionId=id;timestampCount=timestamps;elapsedMillis=elapsed;analyzedAtMillis=analyzed;this.intervals=Collections.unmodifiableList(new ArrayList<RhythmInterval>(intervals));statistics=stats;quantiles=q;histogram=h;pattern=p;windows=Collections.unmodifiableList(new ArrayList<RhythmWindow>(w));trend=t;}
 public String getSessionId(){return sessionId;} public int getTimestampCount(){return timestampCount;} public long getElapsedMillis(){return elapsedMillis;} public long getAnalyzedAtMillis(){return analyzedAtMillis;}
 public List<RhythmInterval> getIntervals(){return intervals;} public RhythmStatistics getStatistics(){return statistics;} public RhythmQuantiles getQuantiles(){return quantiles;} public RhythmHistogram getHistogram(){return histogram;} public RhythmPatternSummary getPattern(){return pattern;} public List<RhythmWindow> getWindows(){return windows;} public RhythmTrend getTrend(){return trend;}
}
