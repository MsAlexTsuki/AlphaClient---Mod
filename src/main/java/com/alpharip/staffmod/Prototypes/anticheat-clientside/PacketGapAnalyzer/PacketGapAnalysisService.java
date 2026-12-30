package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
/** Coordinates validation and analysis with injectable components. */
public final class PacketGapAnalysisService {
 private final PacketGapValidator validator;private final PacketGapAnalysisEngine engine;
 public PacketGapAnalysisService(){this(new PacketGapValidator(),new PacketGapAnalysisEngine());}
 public PacketGapAnalysisService(PacketGapValidator validator,PacketGapAnalysisEngine engine){if(validator==null||engine==null)throw new IllegalArgumentException("Dependencies are required.");this.validator=validator;this.engine=engine;}
 public PacketGapAnalysisResult analyze(PacketGapSnapshot snapshot){return analyze(snapshot,new PacketGapSettings());}
 public PacketGapAnalysisResult analyze(PacketGapSnapshot snapshot,PacketGapSettings settings){PacketGapValidation v=validator.validate(snapshot,settings);return v.isValid()?engine.analyze(snapshot,settings,v):new PacketGapAnalysisResult(v,null,java.util.Collections.<PacketGapObservation>emptyList(),java.util.Collections.<PacketGapDuplicate>emptyList());}
}