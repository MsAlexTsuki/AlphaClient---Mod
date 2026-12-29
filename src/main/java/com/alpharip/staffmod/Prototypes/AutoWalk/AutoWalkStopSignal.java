package com.alpharip.staffmod.autowalk;

/** Condition state supplied by a future host adapter or caller. */
public final class AutoWalkStopSignal { private final String conditionKey; private final boolean active; public AutoWalkStopSignal(String key,boolean active){conditionKey=key;this.active=active;} public String getConditionKey(){return conditionKey;} public boolean isActive(){return active;} }
