package com.alpharip.staffmod.absorptiontimer;

/** Immutable effect identity and original timing information. */
public final class AbsorptionEffect {
    private final String id;
    private final String playerId;
    private final String displayName;
    private final AbsorptionEffectType type;
    private final int amplifier;
    private final long startedAtMillis;
    private final long expiresAtMillis;

    public AbsorptionEffect(String id, String playerId, String displayName,
            AbsorptionEffectType type, int amplifier, long startedAtMillis,
            long expiresAtMillis) {
        this.id = id;
        this.playerId = playerId;
        this.displayName = displayName;
        this.type = type;
        this.amplifier = amplifier;
        this.startedAtMillis = startedAtMillis;
        this.expiresAtMillis = expiresAtMillis;
    }

    public String getId() { return id; }
    public String getPlayerId() { return playerId; }
    public String getDisplayName() { return displayName; }
    public AbsorptionEffectType getType() { return type; }
    public int getAmplifier() { return amplifier; }
    public long getStartedAtMillis() { return startedAtMillis; }
    public long getExpiresAtMillis() { return expiresAtMillis; }
}