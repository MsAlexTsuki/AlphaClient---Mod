package com.alpharip.staffmod.behavioranomalydetector;
import java.util.List;
/** Storage boundary for bounded analysis history. */
public interface AnomalyAnalysisHistory{void add(AnomalyHistoryEntry e,int limit);List<AnomalyHistoryEntry> snapshot();void clear();}