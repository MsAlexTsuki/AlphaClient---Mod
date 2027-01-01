package com.alpharip.staffmod.Prototypes.BurnRateTracker;
/** Integration boundary for a future Minecraft/Forge adapter. */
public interface BurnRateEventSource {
    interface Listener { void onBurnRateEvent(BurnRateEvent event); }
    void register(Listener listener);
    void unregister(Listener listener);
}
