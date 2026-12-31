package com.alpharip.staffmod.prototypes.rodcooldown;

/**
 * Integration boundary for a future Forge item-use listener.
 * This prototype does not register a listener automatically.
 */
public interface RodCastInputSource {
    void onSuccessfulRodCast(String context);
}
