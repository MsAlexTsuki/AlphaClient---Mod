package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Validation, summary statistics and ordered entry views. */
public final class PacketCounterAnalysisResult {
 private final PacketCounterValidation validation;private final PacketCounterStatistics statistics;private final List<PacketCounterEntry> entries;
 public PacketCounterAnalysisResult(PacketCounterValidation validation,PacketCounterStatistics statistics,List<PacketCounterEntry> entries){this.validation=validation;this.statistics=statistics;this.entries=Collections.unmodifiableList(new ArrayList<PacketCounterEntry>(entries));}
 public PacketCounterValidation getValidation(){return validation;}public boolean hasStatistics(){return validation!=null&&validation.isValid()&&statistics!=null;}public PacketCounterStatistics getStatistics(){return statistics;}public List<PacketCounterEntry> getEntries(){return entries;}
}