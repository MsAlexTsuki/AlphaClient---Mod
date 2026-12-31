package com.alpharip.staffmod.prototypes.enchantglinttuner;

/** Immutable input supplied by a future item-render integration adapter. */
public final class GlintRenderContext {
    private final long timeMillis;
    private final float partialTicks;
    public GlintRenderContext(long timeMillis, float partialTicks) {
        this.timeMillis = Math.max(0L, timeMillis);
        this.partialTicks = GlintSettingsValidator.clamp(partialTicks, 0.0F, 1.0F);
    }
    public long getTimeMillis() { return timeMillis; }
    public float getPartialTicks() { return partialTicks; }
}
