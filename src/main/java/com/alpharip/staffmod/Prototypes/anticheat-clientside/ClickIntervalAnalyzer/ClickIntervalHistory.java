package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.List;
public interface ClickIntervalHistory {void add(ClickIntervalAnalysis analysis);List<ClickIntervalHistoryEntry> listNewestFirst();void clear();}