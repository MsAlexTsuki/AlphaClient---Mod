package com.alpharip.staffmod.averagecombatcps;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Compatibility facade preserving the original caller-driven combat CPS API. */
public final class AverageCombatCps {
 private long combatClickCount,combatDurationMillis;
 /** Records one combat click supplied by an external caller. */
 public void recordCombatClick(){combatClickCount++;}
 /** Adds positive caller-measured combat duration, preserving the original behavior. */
 public void addCombatDuration(long durationMillis){if(durationMillis>0L)combatDurationMillis+=durationMillis;}
 /** Returns total recorded clicks divided by accumulated combat duration. */
 public double getAverageCps(){if(combatDurationMillis<=0L)return 0.0D;return combatClickCount*1000.0D/combatDurationMillis;}
 public long getCombatClickCount(){return combatClickCount;}public long getCombatDurationMillis(){return combatDurationMillis;}
 public void reset(){combatClickCount=0L;combatDurationMillis=0L;}
 /** Produces an immutable snapshot of the values held by this compatibility facade. */
 public CombatCpsSample snapshot(){return new CombatCpsSample(combatClickCount,combatDurationMillis);}
 /** Analyses caller-provided session samples without changing this facade's counters. */
 public CombatCpsResult analyze(List<CombatCpsSample> samples,CombatCpsSettings settings){return new CombatCpsService().analyze(samples,settings);}
}