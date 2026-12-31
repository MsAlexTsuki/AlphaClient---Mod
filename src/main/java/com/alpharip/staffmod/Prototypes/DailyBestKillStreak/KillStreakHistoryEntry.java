package com.alpharip.staffmod.prototypes.dailybestkillstreak;
/** Sequence-numbered history item. */
public final class KillStreakHistoryEntry {
 private final long sequence;private final KillStreakRecord record;
 public KillStreakHistoryEntry(long sequence,KillStreakRecord record){if(sequence<1||record==null)throw new IllegalArgumentException("Invalid entry");this.sequence=sequence;this.record=record;}
 public long getSequence(){return sequence;}public KillStreakRecord getRecord(){return record;}
}
