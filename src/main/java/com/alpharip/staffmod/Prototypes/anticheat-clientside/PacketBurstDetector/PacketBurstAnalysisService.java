package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
/** Validates and analyzes a packet-count snapshot using injectable collaborators. */
public final class PacketBurstAnalysisService {
 private final PacketBurstValidator validator;private final PacketBurstAnalysisEngine engine;
 public PacketBurstAnalysisService(){this(new PacketBurstValidator(),new PacketBurstAnalysisEngine());}
 public PacketBurstAnalysisService(PacketBurstValidator validator,PacketBurstAnalysisEngine engine){if(validator==null||engine==null)throw new IllegalArgumentException("Dependencies are required.");this.validator=validator;this.engine=engine;}
 public PacketBurstAnalysisResult analyze(PacketBurstSnapshot snapshot,PacketBurstSettings settings){PacketBurstValidation v=validator.validate(snapshot,settings);return v.isValid()?engine.analyze(snapshot,settings,v):new PacketBurstAnalysisResult(v,null,java.util.Collections.<PacketBurstWindowResult>emptyList());}
}