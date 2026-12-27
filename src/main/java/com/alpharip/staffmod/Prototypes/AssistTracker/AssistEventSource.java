package com.alpharip.staffmod.prototypes.assisttracker;

/**
 * Integration boundary for a future verified Forge damage/death event adapter.
 * This interface is not registered and does not observe Minecraft events by itself.
 */
public interface AssistEventSource {
    void onDamage(DamageEvent event);
    AssistResult onPlayerKill(String victimId, String victimName, String killerId, long timestamp);
}
