package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
/** Validates and analyzes snapshots with injectable collaborators. */
public final class PacketCounterAnalysisService {
 private final PacketCounterValidator validator;private final PacketCounterAnalysisEngine engine;
 public PacketCounterAnalysisService(){this(new PacketCounterValidator(),new PacketCounterAnalysisEngine());}
 public PacketCounterAnalysisService(PacketCounterValidator validator,PacketCounterAnalysisEngine engine){if(validator==null||engine==null)throw new IllegalArgumentException("Dependencies are required.");this.validator=validator;this.engine=engine;}
 public PacketCounterAnalysisResult analyze(PacketCounterSnapshot snapshot){return analyze(snapshot,new PacketCounterSettings());}
 public PacketCounterAnalysisResult analyze(PacketCounterSnapshot snapshot,PacketCounterSettings settings){PacketCounterValidation v=validator.validate(snapshot,settings);return v.isValid()?engine.analyze(snapshot,settings,v):new PacketCounterAnalysisResult(v,null,java.util.Collections.<PacketCounterEntry>emptyList());}
}