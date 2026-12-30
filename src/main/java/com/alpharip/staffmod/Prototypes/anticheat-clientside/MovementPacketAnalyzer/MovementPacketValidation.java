package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable validation outcome. */
public final class MovementPacketValidation {
 private final List<String> issues;
 public MovementPacketValidation(List<String> issues){this.issues=Collections.unmodifiableList(new ArrayList<String>(issues));}
 public boolean isValid(){return issues.isEmpty();}
 public List<String> getIssues(){return issues;}
}