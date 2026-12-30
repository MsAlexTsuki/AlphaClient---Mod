package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validation state and diagnostics. */
public final class PacketOrderValidation {
 private final List<String> issues;public PacketOrderValidation(List<String> issues){this.issues=Collections.unmodifiableList(new ArrayList<String>(issues));}
 public boolean isValid(){return issues.isEmpty();}public List<String> getIssues(){return issues;}
}