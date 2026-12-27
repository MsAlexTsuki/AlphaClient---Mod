package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.queue;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.config.SocialClientSettings;

/** Calculates bounded exponential retry delays; it does not perform retries itself. */
public final class SocialRetryPolicy {
    private final SocialClientSettings settings;

    public SocialRetryPolicy(SocialClientSettings settings) {
        if (settings == null) throw new IllegalArgumentException("settings are required");
        this.settings = settings;
    }

    public boolean canRetry(int attempts) { return attempts < settings.getMaximumAttempts(); }

    public long nextAttemptAt(int attempts, long now) {
        int exponent = Math.max(0, Math.min(20, attempts - 1));
        long base = settings.getRetryBaseDelayMillis();
        long delay = base;
        for (int i = 0; i < exponent && delay < settings.getRetryMaximumDelayMillis(); i++) {
            delay = Math.min(settings.getRetryMaximumDelayMillis(), delay > Long.MAX_VALUE / 2 ? Long.MAX_VALUE : delay * 2);
        }
        return now + delay;
    }
}
