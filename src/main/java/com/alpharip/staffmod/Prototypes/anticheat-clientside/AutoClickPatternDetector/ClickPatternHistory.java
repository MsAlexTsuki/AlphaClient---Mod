package com.alpharip.staffmod.autoclickpatterndetector;
import java.util.List;
/** Replaceable local history contract. */
public interface ClickPatternHistory{void add(ClickPatternHistoryEntry entry,int limit);List<ClickPatternHistoryEntry> snapshot();void clear();}