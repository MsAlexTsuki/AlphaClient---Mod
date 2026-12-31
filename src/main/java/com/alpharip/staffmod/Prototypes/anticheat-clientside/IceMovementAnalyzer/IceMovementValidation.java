package com.alpharip.staffmod.prototypes.anticheatclientside.icemovementanalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable structural validation diagnostics. */
public final class IceMovementValidation {
 private final List<String> issues;
 public IceMovementValidation(List<String> issues){this.issues=Collections.unmodifiableList(issues==null?new ArrayList<String>():new ArrayList<String>(issues));}
 public boolean isValid(){return issues.isEmpty();}public List<String> getIssues(){return issues;}
}