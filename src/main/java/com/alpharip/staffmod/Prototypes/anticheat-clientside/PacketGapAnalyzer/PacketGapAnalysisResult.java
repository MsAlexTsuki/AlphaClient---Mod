package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validation, ordered observations, duplicate findings and summary. */
public final class PacketGapAnalysisResult {
 private final PacketGapValidation validation;private final PacketGapStatistics statistics;private final List<PacketGapObservation> observations;private final List<PacketGapDuplicate> duplicates;
 public PacketGapAnalysisResult(PacketGapValidation validation,PacketGapStatistics statistics,List<PacketGapObservation> observations,List<PacketGapDuplicate> duplicates){this.validation=validation;this.statistics=statistics;this.observations=Collections.unmodifiableList(new ArrayList<PacketGapObservation>(observations));this.duplicates=Collections.unmodifiableList(new ArrayList<PacketGapDuplicate>(duplicates));}
 public PacketGapValidation getValidation(){return validation;}public PacketGapStatistics getStatistics(){return statistics;}public boolean hasStatistics(){return validation!=null&&validation.isValid()&&statistics!=null;}public List<PacketGapObservation> getObservations(){return observations;}public List<PacketGapDuplicate> getDuplicates(){return duplicates;}
}