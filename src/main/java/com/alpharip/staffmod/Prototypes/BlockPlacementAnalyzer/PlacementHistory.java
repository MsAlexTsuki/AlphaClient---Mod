package com.alpharip.staffmod.blockplacementanalyzer;
import java.util.List;public interface PlacementHistory {void add(PlacementHistoryEntry e);List<PlacementHistoryEntry> list();void clear();}
