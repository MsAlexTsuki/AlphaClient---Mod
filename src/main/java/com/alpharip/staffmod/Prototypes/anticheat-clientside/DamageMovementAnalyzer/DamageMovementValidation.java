package com.alpharip.staffmod.prototypes.anticheatclientside.damagemovementanalyzer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable input validation outcome. */
public final class DamageMovementValidation {
 private final List<String> issues;
 public DamageMovementValidation(List<String> issues){this.issues=Collections.unmodifiableList(new ArrayList<String>(issues==null?Collections.<String>emptyList():issues));}
 public List<String> getIssues(){return issues;} public boolean isValid(){return issues.isEmpty();}
}
