package com.alpharip.staffmod.detectioncenter.cooldown;
/** Feature-specific domain algorithms for DetectionCooldown: clock-aware cooldown readiness. */
public final class CooldownEngine {
 public boolean isReady(long lastTriggeredAt,long nowMillis,long cooldownMillis){
 if(cooldownMillis<0L)throw new IllegalArgumentException("cooldownMillis cannot be negative");
 if(lastTriggeredAt==Long.MIN_VALUE)return true;if(nowMillis<lastTriggeredAt)return false;
 return nowMillis-lastTriggeredAt>=cooldownMillis;
}
}