package com.alpharip.staffmod.Prototypes.Back;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable point-in-time view of all records and aggregate statistics. */
public final class BackSnapshot {
 private final List<BackRecord> records; private final BackStatistics statistics;
 public BackSnapshot(List<BackRecord> records,BackStatistics statistics){this.records=Collections.unmodifiableList(new ArrayList<BackRecord>(records));this.statistics=statistics;}
 public List<BackRecord> getRecords(){return records;} public BackStatistics getStatistics(){return statistics;}
}