package com.alpharip.staffmod.prototypes.anticheatclientside.contextawaredetection;
/** Result of evaluating one rule. */
public final class ContextRuleResult {
 private final String ruleId,observedValue,diagnostic; private final boolean matched;
 public ContextRuleResult(String id,boolean matched,String observed,String diagnostic){ruleId=id;this.matched=matched;observedValue=observed;this.diagnostic=diagnostic;}
 public String getRuleId(){return ruleId;} public boolean isMatched(){return matched;} public String getObservedValue(){return observedValue;} public String getDiagnostic(){return diagnostic;}
}
