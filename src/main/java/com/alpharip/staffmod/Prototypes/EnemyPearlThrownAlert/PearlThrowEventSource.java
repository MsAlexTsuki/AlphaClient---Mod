package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

/**
 * Integration boundary for a future Forge adapter.
 * This prototype intentionally provides no event registration or automatic detection.
 */
public interface PearlThrowEventSource {
    void setListener(Listener listener);
    interface Listener { void onPearlThrown(PearlThrowDetection detection); }
}
