package com.alpharip.staffmod.prototypes.anticheatclientside.contextawaredetection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/** Validates and evaluates caller-defined rules against supplied attributes. */
public final class ContextAwareDetectionService {
 private final ContextRuleValidator validator=new ContextRuleValidator();private final ContextRuleEvaluator evaluator=new ContextRuleEvaluator();private final int maximumRules;
 public ContextAwareDetectionService(){this(256);} public ContextAwareDetectionService(int max){maximumRules=max;}
 public ContextEvaluation evaluate(Map<String,String> attributes,List<ContextRule> rules){
  ContextSnapshot snapshot=new ContextSnapshot(attributes);ContextRuleValidation validation=validator.validate(snapshot,rules,maximumRules);List<ContextRuleResult> results=new ArrayList<ContextRuleResult>();
  if(validation.isValid())for(ContextRule r:rules)try{results.add(evaluator.evaluate(snapshot,r));}catch(RuntimeException ex){results.add(new ContextRuleResult(r.getId(),false,snapshot.get(r.getKey()),"Evaluation failed: "+ex.getClass().getSimpleName()));}
  return new ContextEvaluation(validation,results);
 }
}
