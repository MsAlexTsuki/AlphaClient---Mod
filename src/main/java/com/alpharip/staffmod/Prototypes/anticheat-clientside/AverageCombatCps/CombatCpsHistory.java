package com.alpharip.staffmod.averagecombatcps;
import java.util.List;
/** Replaceable history contract for aggregate results. */
public interface CombatCpsHistory{void add(CombatCpsHistoryEntry entry,int limit);List<CombatCpsHistoryEntry> snapshot();void clear();}