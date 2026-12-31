package com.alpharip.staffmod.behavioranomalydetector;
/** Timestamped record of one completed analysis. */
public final class AnomalyHistoryEntry{private final long at;private final AnomalyAnalysisResult result;public AnomalyHistoryEntry(long a,AnomalyAnalysisResult r){at=a;result=r;}public long getRecordedAtMillis(){return at;}public AnomalyAnalysisResult getResult(){return result;}}