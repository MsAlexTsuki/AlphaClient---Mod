package com.alpharip.staffmod.prototypes.blockplacing;
/** Immutable policy and audit settings. */
public final class PlacementSettings  {
    
     private final boolean enabled,auditAllowed,auditDenied;
    private final PlacementDecision fallback;
    private final int capacity,cooldown;
    
     public PlacementSettings(boolean enabled,boolean auditAllowed,boolean auditDenied,PlacementDecision fallback,int capacity,int cooldown) {
        if(fallback==null||capacity<1||cooldown<0)throw new IllegalArgumentException("Invalid settings.");
        this.enabled=enabled;
        this.auditAllowed=auditAllowed;
        this.auditDenied=auditDenied;
        this.fallback=fallback;
        this.capacity=capacity;
        this.cooldown=cooldown;

    }
    
     public boolean isEnabled() {
        return enabled;

    }
    public boolean auditAllowed() {
        return auditAllowed;

    }
    public boolean auditDenied() {
        return auditDenied;

    }
    public PlacementDecision getFallback() {
        return fallback;

    }
    public int getCapacity() {
        return capacity;

    }
    public int getCooldown() {
        return cooldown;

    }
    

}
