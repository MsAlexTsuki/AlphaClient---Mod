package com.alpharip.staffmod.Prototypes.DailyMissions;
import java.util.List;
public interface MissionHistory { void append(MissionRecord record); List<MissionRecord> snapshot(); void clear(); }