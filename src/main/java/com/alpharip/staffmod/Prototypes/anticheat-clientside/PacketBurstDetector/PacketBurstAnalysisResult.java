package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Validation, aggregate metrics and per-window threshold outcomes. */
public final class PacketBurstAnalysisResult {
 private final PacketBurstValidation validation;private final PacketBurstStatistics statistics;private final List<PacketBurstWindowResult> windows;
 public PacketBurstAnalysisResult(PacketBurstValidation validation,PacketBurstStatistics statistics,List<PacketBurstWindowResult> windows){this.validation=validation;this.statistics=statistics;this.windows=Collections.unmodifiableList(new ArrayList<PacketBurstWindowResult>(windows));}
 public PacketBurstValidation getValidation(){return validation;}public boolean hasStatistics(){return validation!=null&&validation.isValid()&&statistics!=null;}public PacketBurstStatistics getStatistics(){return statistics;}public List<PacketBurstWindowResult> getWindowResults(){return windows;}
}