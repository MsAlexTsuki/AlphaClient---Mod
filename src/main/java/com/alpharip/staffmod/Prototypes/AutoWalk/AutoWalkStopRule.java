package com.alpharip.staffmod.autowalk;

/** Caller-defined stop-condition key; no built-in Minecraft condition is assumed. */
public final class AutoWalkStopRule { private final String id,conditionKey,description; private final boolean enabled;
 public AutoWalkStopRule(String id,String conditionKey,String description,boolean enabled){this.id=id;this.conditionKey=conditionKey;this.description=description;this.enabled=enabled;}
 public String getId(){return id;} public String getConditionKey(){return conditionKey;} public String getDescription(){return description;} public boolean isEnabled(){return enabled;}
}
