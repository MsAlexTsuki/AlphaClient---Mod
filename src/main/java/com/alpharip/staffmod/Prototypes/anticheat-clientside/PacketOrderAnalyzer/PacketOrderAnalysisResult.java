package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable analysis result with validation, summary and adjacent transitions. */
public final class PacketOrderAnalysisResult {
 private final PacketOrderValidation validation;private final PacketOrderStatistics statistics;private final List<PacketOrderTransition> transitions;private final boolean nonDecreasing;
 public PacketOrderAnalysisResult(PacketOrderValidation validation,PacketOrderStatistics statistics,List<PacketOrderTransition> transitions,boolean nonDecreasing){this.validation=validation;this.statistics=statistics;this.transitions=Collections.unmodifiableList(new ArrayList<PacketOrderTransition>(transitions));this.nonDecreasing=nonDecreasing;}
 public PacketOrderValidation getValidation(){return validation;}public PacketOrderStatistics getStatistics(){return statistics;}public boolean hasStatistics(){return validation!=null&&validation.isValid()&&statistics!=null;}public List<PacketOrderTransition> getTransitions(){return transitions;}public boolean isNonDecreasing(){return hasStatistics()&&nonDecreasing;}
}