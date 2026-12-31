package com.alpharip.staffmod.prototypes.anticheatclientside.contextawaredetection;
/** Evaluates one validated comparison against an immutable snapshot. */
public final class ContextRuleEvaluator {
 public ContextRuleResult evaluate(ContextSnapshot c,ContextRule r){
  String a=c.get(r.getKey());boolean present=c.contains(r.getKey()),m=false;
  switch(r.getOperator()){
   case EXISTS:m=present;break;case MISSING:m=!present;break;
   case EQUALS:m=present&&a.equals(r.getExpectedValue());break;case NOT_EQUALS:m=present&&!a.equals(r.getExpectedValue());break;
   case CONTAINS:m=present&&a.contains(r.getExpectedValue());break;case STARTS_WITH:m=present&&a.startsWith(r.getExpectedValue());break;case ENDS_WITH:m=present&&a.endsWith(r.getExpectedValue());break;
   case NUMERIC_GREATER_THAN:m=present&&Double.parseDouble(a)>Double.parseDouble(r.getExpectedValue());break;
   case NUMERIC_GREATER_THAN_OR_EQUAL:m=present&&Double.parseDouble(a)>=Double.parseDouble(r.getExpectedValue());break;
   case NUMERIC_LESS_THAN:m=present&&Double.parseDouble(a)<Double.parseDouble(r.getExpectedValue());break;
   case NUMERIC_LESS_THAN_OR_EQUAL:m=present&&Double.parseDouble(a)<=Double.parseDouble(r.getExpectedValue());break;
   default:return new ContextRuleResult(r.getId(),false,a,"Unsupported operator.");
  }
  return new ContextRuleResult(r.getId(),m,a,m?"Condition matched.":present?"Condition did not match.":"Context key is absent.");
 }
}
