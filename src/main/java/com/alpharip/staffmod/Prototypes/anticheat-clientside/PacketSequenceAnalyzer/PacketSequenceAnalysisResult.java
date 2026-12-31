package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketSequenceAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;
/** Immutable validation, ordered entries, statistics, and optional frequencies. */
public final class PacketSequenceAnalysisResult {
 private final PacketSequenceValidation validation;private final PacketSequenceStatistics statistics;private final List<PacketSequenceEntry> entries;private final Map<String,Integer> frequencies;
 public PacketSequenceAnalysisResult(PacketSequenceValidation validation,PacketSequenceStatistics statistics,List<PacketSequenceEntry> entries,Map<String,Integer> frequencies){this.validation=validation;this.statistics=statistics;this.entries=Collections.unmodifiableList(new ArrayList<PacketSequenceEntry>(entries));this.frequencies=Collections.unmodifiableMap(new LinkedHashMap<String,Integer>(frequencies));}
 public PacketSequenceValidation getValidation(){return validation;}public PacketSequenceStatistics getStatistics(){return statistics;}public boolean hasStatistics(){return validation!=null&&validation.isValid()&&statistics!=null;}public List<PacketSequenceEntry> getEntries(){return entries;}public Map<String,Integer> getFrequencies(){return frequencies;}
}