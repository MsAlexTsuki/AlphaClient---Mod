package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.List;
/** Replaceable bounded history contract. */
public interface RhythmHistory {void add(RhythmHistoryEntry entry);List<RhythmHistoryEntry> listNewestFirst();void clear();}
