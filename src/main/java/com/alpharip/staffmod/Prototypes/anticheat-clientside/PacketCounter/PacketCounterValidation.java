package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validation status and diagnostic messages. */
public final class PacketCounterValidation {
 private final List<String> issues;public PacketCounterValidation(List<String> issues){this.issues=Collections.unmodifiableList(new ArrayList<String>(issues));}
 public boolean isValid(){return issues.isEmpty();}public List<String> getIssues(){return issues;}
}