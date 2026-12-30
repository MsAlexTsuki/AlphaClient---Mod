package com.alpharip.staffmod.prototypes.anticheatclientside.contextawaredetection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/** Validates context rule definitions before evaluation. */
public final class ContextRuleValidator {
 public ContextRuleValidation validate(ContextSnapshot context,List<ContextRule> rules,int maximumRules){
  List<String> issues=new ArrayList<String>(); if(context==null)issues.add("Context snapshot is missing."); if(rules==null)issues.add("Rule list is missing."); if(maximumRules<1)issues.add("Maximum rule count must be positive.");
  if(rules!=null){if(rules.size()>maximumRules)issues.add("Rule count exceeds configured maximum.");Set<String> ids=new HashSet<String>();
   for(int i=0;i<rules.size();i++){ContextRule r=rules.get(i);if(r==null){issues.add("Rule at index "+i+" is null.");continue;}
    if(r.getId()==null||r.getId().trim().isEmpty())issues.add("Rule at index "+i+" has no identifier.");else if(!ids.add(r.getId().trim()))issues.add("Duplicate rule identifier: "+r.getId().trim());
    if(r.getKey()==null||r.getKey().trim().isEmpty())issues.add("Rule "+r.getId()+" has no context key.");if(r.getOperator()==null)issues.add("Rule "+r.getId()+" has no operator.");
    ContextRuleOperator op=r.getOperator();boolean needs=op!=null&&op!=ContextRuleOperator.EXISTS&&op!=ContextRuleOperator.MISSING;
    if(needs&&r.getExpectedValue()==null)issues.add("Rule "+r.getId()+" requires an expected value.");
    if(isNumeric(op)&&r.getExpectedValue()!=null)try{Double.parseDouble(r.getExpectedValue());}catch(NumberFormatException ex){issues.add("Rule "+r.getId()+" has a non-numeric expected value.");}
   }
  }return new ContextRuleValidation(issues);
 }
 private boolean isNumeric(ContextRuleOperator o){return o==ContextRuleOperator.NUMERIC_GREATER_THAN||o==ContextRuleOperator.NUMERIC_GREATER_THAN_OR_EQUAL||o==ContextRuleOperator.NUMERIC_LESS_THAN||o==ContextRuleOperator.NUMERIC_LESS_THAN_OR_EQUAL;}
}
