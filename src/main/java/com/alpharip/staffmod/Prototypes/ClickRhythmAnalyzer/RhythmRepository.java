package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.List;
/** Replaceable analysis-storage contract. */
public interface RhythmRepository { boolean save(RhythmAnalysis analysis); RhythmAnalysis find(String sessionId); List<RhythmAnalysis> list(); boolean remove(String sessionId); void clear(); }
