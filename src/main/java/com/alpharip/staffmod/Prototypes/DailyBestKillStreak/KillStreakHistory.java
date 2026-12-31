package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.util.List;
public interface KillStreakHistory {void add(KillStreakRecord record);List<KillStreakHistoryEntry> snapshot();void clear();}
