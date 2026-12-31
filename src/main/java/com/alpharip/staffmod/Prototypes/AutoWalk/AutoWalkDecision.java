package com.alpharip.staffmod.autowalk;

public final class AutoWalkDecision { private final AutoWalkDecisionCode code; private final String matchedConditionKey; private final long timestampMillis;
 public AutoWalkDecision(AutoWalkDecisionCode code,String key,long timestamp){this.code=code;matchedConditionKey=key;timestampMillis=timestamp;}
 public AutoWalkDecisionCode getCode(){return code;} public String getMatchedConditionKey(){return matchedConditionKey;} public long getTimestampMillis(){return timestampMillis;} public boolean shouldStop(){return code==AutoWalkDecisionCode.STOP_REQUESTED;}
}
