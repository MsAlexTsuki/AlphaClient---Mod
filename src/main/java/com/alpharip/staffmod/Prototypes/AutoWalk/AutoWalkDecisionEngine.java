package com.alpharip.staffmod.autowalk;

import java.util.List; public final class AutoWalkDecisionEngine {
 public AutoWalkDecision evaluate(boolean enabled,List<AutoWalkStopRule> rules,AutoWalkEvaluationContext context){
  if(!enabled)return new AutoWalkDecision(AutoWalkDecisionCode.MODULE_DISABLED,null,context==null?-1L:context.getTimestampMillis());
  if(context==null||context.getTimestampMillis()<0L)return new AutoWalkDecision(AutoWalkDecisionCode.INVALID_CONTEXT,null,-1L);
  if(rules!=null)for(AutoWalkStopRule r:rules){if(r==null||!r.isEnabled())continue;for(AutoWalkStopSignal s:context.getSignals())
   if(s!=null&&s.isActive()&&r.getConditionKey().equals(s.getConditionKey()))return new AutoWalkDecision(AutoWalkDecisionCode.STOP_REQUESTED,r.getConditionKey(),context.getTimestampMillis());}
  return new AutoWalkDecision(AutoWalkDecisionCode.CONTINUE_ALLOWED,null,context.getTimestampMillis());
 }
}
