package com.alpharip.staffmod.autowalk;

import java.util.*; public final class AutoWalkDecisionService {
 private final AutoWalkStopRuleStore store; private final AutoWalkStopRuleValidator validator; private final AutoWalkDecisionEngine engine;
 public AutoWalkDecisionService(){this(new InMemoryAutoWalkStopRuleStore(),new AutoWalkStopRuleValidator(),new AutoWalkDecisionEngine());}
 public AutoWalkDecisionService(AutoWalkStopRuleStore s,AutoWalkStopRuleValidator v,AutoWalkDecisionEngine e){if(s==null||v==null||e==null)throw new IllegalArgumentException("dependencies");store=s;validator=v;engine=e;}
 public synchronized AutoWalkResult addRule(AutoWalkStopRule r){if(!validator.isValid(r))return result(AutoWalkResultCode.INVALID_RULE,"Stop rule is invalid.");if(store.find(r.getId())!=null)return result(AutoWalkResultCode.DUPLICATE_ID,"Stop rule ID already exists.");store.save(r);return result(AutoWalkResultCode.SUCCESS,"Stop rule added.");}
 public synchronized AutoWalkResult updateRule(AutoWalkStopRule r){if(!validator.isValid(r))return result(AutoWalkResultCode.INVALID_RULE,"Stop rule is invalid.");if(store.find(r.getId())==null)return result(AutoWalkResultCode.NOT_FOUND,"Stop rule was not found.");store.save(r);return result(AutoWalkResultCode.SUCCESS,"Stop rule updated.");}
 public synchronized AutoWalkResult removeRule(String id){return store.remove(id)?result(AutoWalkResultCode.SUCCESS,"Stop rule removed."):result(AutoWalkResultCode.NOT_FOUND,"Stop rule was not found.");}
 public synchronized List<AutoWalkStopRule> getRules(){return store.list();} public synchronized AutoWalkDecision evaluate(boolean enabled,AutoWalkEvaluationContext c){return engine.evaluate(enabled,store.list(),c);}
 private AutoWalkResult result(AutoWalkResultCode c,String m){return new AutoWalkResult(c,m);}
}
