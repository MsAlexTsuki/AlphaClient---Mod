package com.alpharip.staffmod.staffops.ideas;

/** Optional exact-match filters; null means unconstrained. */
public final class InvestigationRuleQuery {
 private final String name,signal,response;
 public InvestigationRuleQuery(String name,String signal,String response){this.name=name;this.signal=signal;this.response=response;}
 public String getName(){return name;}public String getSignal(){return signal;}public String getResponse(){return response;}
}
