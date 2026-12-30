package com.alpharip.staffmod.prototypes.anticheatclientside.decelerationanalyzer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable validation diagnostics. */
public final class DecelerationValidation {
 private final List<String> issues;
 public DecelerationValidation(List<String> issues){this.issues=Collections.unmodifiableList(new ArrayList<String>(issues==null?Collections.<String>emptyList():issues));}
 public List<String> getIssues(){return issues;} public boolean isValid(){return issues.isEmpty();}
}
