package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validation status and diagnostics. */
public final class PacketBurstValidation {
 private final List<String> issues;public PacketBurstValidation(List<String> issues){this.issues=Collections.unmodifiableList(new ArrayList<String>(issues));}
 public boolean isValid(){return issues.isEmpty();}public List<String> getIssues(){return issues;}
}