package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
/** Coordinates validation and order analysis with injectable collaborators. */
public final class PacketOrderAnalysisService {
 private final PacketOrderValidator validator;private final PacketOrderAnalysisEngine engine;
 public PacketOrderAnalysisService(){this(new PacketOrderValidator(),new PacketOrderAnalysisEngine());}
 public PacketOrderAnalysisService(PacketOrderValidator validator,PacketOrderAnalysisEngine engine){if(validator==null||engine==null)throw new IllegalArgumentException("Dependencies are required.");this.validator=validator;this.engine=engine;}
 public PacketOrderAnalysisResult analyze(PacketOrderSnapshot snapshot){return analyze(snapshot,new PacketOrderSettings());}
 public PacketOrderAnalysisResult analyze(PacketOrderSnapshot snapshot,PacketOrderSettings settings){PacketOrderValidation v=validator.validate(snapshot,settings);return v.isValid()?engine.analyze(snapshot,settings,v):new PacketOrderAnalysisResult(v,null,java.util.Collections.<PacketOrderTransition>emptyList(),false);}
}