package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Complete descriptive result for one click-timing session. */
public final class ClickConsistencyAnalysis {
 private final String sessionId;private final ClickConsistencyStatistics statistics;private final ClickIntervalStatistics intervals;
 private final ClickConsistencyScore score;private final List<ClickConsistencyWindow> windows;private final List<ClickConsistencyChange> changes;private final ClickIntervalDistribution distribution;
 public ClickConsistencyAnalysis(String id,ClickConsistencyStatistics stats,ClickIntervalStatistics intervals,ClickConsistencyScore score,List<ClickConsistencyWindow>w,List<ClickConsistencyChange>c,ClickIntervalDistribution d){
  sessionId=id;statistics=stats;this.intervals=intervals;this.score=score;windows=Collections.unmodifiableList(new ArrayList<ClickConsistencyWindow>(w));changes=Collections.unmodifiableList(new ArrayList<ClickConsistencyChange>(c));distribution=d;
 }
 public String getSessionId(){return sessionId;}public ClickConsistencyStatistics getStatistics(){return statistics;}public ClickIntervalStatistics getIntervals(){return intervals;}
 public ClickConsistencyScore getScore(){return score;}public List<ClickConsistencyWindow> getWindows(){return windows;}public List<ClickConsistencyChange> getChanges(){return changes;}public ClickIntervalDistribution getDistribution(){return distribution;}
}
