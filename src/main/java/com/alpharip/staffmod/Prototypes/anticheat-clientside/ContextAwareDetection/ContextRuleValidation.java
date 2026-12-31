package com.alpharip.staffmod.prototypes.anticheatclientside.contextawaredetection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable validation outcome. */
public final class ContextRuleValidation {
 private final List<String> issues;
 public ContextRuleValidation(List<String> issues){this.issues=Collections.unmodifiableList(new ArrayList<String>(issues==null?Collections.<String>emptyList():issues));}
 public List<String> getIssues(){return issues;} public boolean isValid(){return issues.isEmpty();}
}
