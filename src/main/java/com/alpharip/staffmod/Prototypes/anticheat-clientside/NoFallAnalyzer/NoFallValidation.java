package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable structural validation outcome. */
public final class NoFallValidation {
 private final List<String> issues;public NoFallValidation(List<String> issues){this.issues=Collections.unmodifiableList(new ArrayList<String>(issues));}
 public boolean isValid(){return issues.isEmpty();}public List<String> getIssues(){return issues;}
}