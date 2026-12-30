package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketSequenceAnalyzer;
/** Coordinates validation and analysis with injectable collaborators. */
public final class PacketSequenceAnalysisService {
 private final PacketSequenceValidator validator;private final PacketSequenceAnalysisEngine engine;
 public PacketSequenceAnalysisService(){this(new PacketSequenceValidator(),new PacketSequenceAnalysisEngine());}
 public PacketSequenceAnalysisService(PacketSequenceValidator validator,PacketSequenceAnalysisEngine engine){if(validator==null||engine==null)throw new IllegalArgumentException("Dependencies are required.");this.validator=validator;this.engine=engine;}
 public PacketSequenceAnalysisResult analyze(PacketSequenceSnapshot snapshot){return analyze(snapshot,new PacketSequenceSettings());}
 public PacketSequenceAnalysisResult analyze(PacketSequenceSnapshot snapshot,PacketSequenceSettings settings){PacketSequenceValidation v=validator.validate(snapshot,settings);return v.isValid()?engine.analyze(snapshot,settings,v):new PacketSequenceAnalysisResult(v,null,java.util.Collections.<PacketSequenceEntry>emptyList(),java.util.Collections.<String,Integer>emptyMap());}
}