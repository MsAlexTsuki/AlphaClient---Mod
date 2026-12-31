package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable insertion-ordered defensive copy of rule definitions. */
public final class InvestigationRuleSnapshot {
 private final List<InvestigationDetectionRules.Rule> rules;
 public InvestigationRuleSnapshot(List<InvestigationDetectionRules.Rule> rules){this.rules=Collections.unmodifiableList(new ArrayList<InvestigationDetectionRules.Rule>(rules==null?Collections.<InvestigationDetectionRules.Rule>emptyList():rules));}
 public List<InvestigationDetectionRules.Rule> getRules(){return rules;} public int size(){return rules.size();} public boolean isEmpty(){return rules.isEmpty();}
}
