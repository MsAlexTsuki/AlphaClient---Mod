package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.config;

/** Immutable limits and behavior settings for the local social client prototype. */
public final class SocialClientSettings {
    private final boolean enabled;
    private final int maximumQueuedRequests;
    private final int maximumAttempts;
    private final long retryBaseDelayMillis;
    private final long retryMaximumDelayMillis;

    public SocialClientSettings(boolean enabled, int maximumQueuedRequests, int maximumAttempts,
            long retryBaseDelayMillis, long retryMaximumDelayMillis) {
        this.enabled = enabled;
        this.maximumQueuedRequests = Math.max(1, maximumQueuedRequests);
        this.maximumAttempts = Math.max(1, maximumAttempts);
        this.retryBaseDelayMillis = Math.max(0L, retryBaseDelayMillis);
        this.retryMaximumDelayMillis = Math.max(this.retryBaseDelayMillis, retryMaximumDelayMillis);
    }

    public static SocialClientSettings defaults() {
        return new SocialClientSettings(true, 250, 4, 1000L, 60000L);
    }

    public boolean isEnabled() { return enabled; }
    public int getMaximumQueuedRequests() { return maximumQueuedRequests; }
    public int getMaximumAttempts() { return maximumAttempts; }
    public long getRetryBaseDelayMillis() { return retryBaseDelayMillis; }
    public long getRetryMaximumDelayMillis() { return retryMaximumDelayMillis; }
}
