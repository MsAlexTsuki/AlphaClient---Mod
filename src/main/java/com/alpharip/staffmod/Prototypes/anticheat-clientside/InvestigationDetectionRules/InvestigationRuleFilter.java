package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Selects rule definitions by exact field equality without changing the snapshot. */
public final class InvestigationRuleFilter {
 public List<InvestigationDetectionRules.Rule> filter(InvestigationRuleSnapshot snapshot,InvestigationRuleQuery query){
  List<InvestigationDetectionRules.Rule> selected=new ArrayList<InvestigationDetectionRules.Rule>();if(snapshot==null||query==null)return Collections.unmodifiableList(selected);
  for(InvestigationDetectionRules.Rule rule:snapshot.getRules())if(rule!=null&&matches(query.getName(),rule.getName())&&matches(query.getSignal(),rule.getSignal())&&matches(query.getResponse(),rule.getResponse()))selected.add(rule);
  return Collections.unmodifiableList(selected);
 }
 private boolean matches(String expected,String actual){return expected==null||expected.equals(actual);}
}
