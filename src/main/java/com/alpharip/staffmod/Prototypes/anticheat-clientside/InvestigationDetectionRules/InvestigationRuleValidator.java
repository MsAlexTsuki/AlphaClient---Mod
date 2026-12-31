package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.List;
/** Validates structure without inventing rule semantics. */
public final class InvestigationRuleValidator {
 public InvestigationRuleValidation validate(InvestigationRuleSnapshot snapshot,InvestigationRuleSettings settings){
  List<String> m=new ArrayList<String>(); if(snapshot==null)m.add("Snapshot is missing."); if(settings==null)m.add("Settings are missing.");
  if(settings!=null&&settings.getMaximumRules()<=0)m.add("Maximum rule count must be greater than zero.");
  if(snapshot!=null&&settings!=null&&settings.getMaximumRules()>0&&snapshot.size()>settings.getMaximumRules())m.add("Snapshot exceeds the configured analysis limit.");
  if(snapshot!=null)for(int i=0;i<snapshot.size();i++)if(snapshot.getRules().get(i)==null){m.add("Null rule at index "+i+".");break;}
  return new InvestigationRuleValidation(m.isEmpty(),m);
 }
}
