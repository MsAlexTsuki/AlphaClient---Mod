package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

public final class FeatureFlagAuditEntry {
    private final String key, actor, reason;
    private final boolean enabled;
    private final long timestamp;
    public FeatureFlagAuditEntry(String key, boolean enabled, String actor, String reason, long timestamp){
        this.key=FeatureFlagValidator.requireKey(key); this.enabled=enabled;
        this.actor=actor==null?"local":actor; this.reason=reason==null?"":reason; this.timestamp=timestamp;
    }
    public String getKey(){return key;} public boolean isEnabled(){return enabled;}
    public String getActor(){return actor;} public String getReason(){return reason;} public long getTimestamp(){return timestamp;}
}
