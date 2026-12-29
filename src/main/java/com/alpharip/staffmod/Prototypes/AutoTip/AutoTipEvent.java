package com.alpharip.staffmod.autotip;

public final class AutoTipEvent {
 private final AutoTipEventType type; private final String ruleId,message; private final long timestampMillis;
 public AutoTipEvent(AutoTipEventType t,String id,String m,long at){type=t;ruleId=id;message=m;timestampMillis=at;}
 public AutoTipEventType getType(){return type;} public String getRuleId(){return ruleId;} public String getMessage(){return message;} public long getTimestampMillis(){return timestampMillis;}
}
