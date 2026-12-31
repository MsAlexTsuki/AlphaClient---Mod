package com.alpharip.staffmod.prototypes.enchantglinttuner;

/** Render parameters only; this object does not draw or replace Minecraft's glint pass. */
public final class GlintRenderStyle {
    private final boolean enabled;
    private final int argb;
    private final float speed;
    private final GlintAnimation animation;
    public GlintRenderStyle(boolean enabled, int argb, float speed, GlintAnimation animation) {
        this.enabled = enabled; this.argb = argb; this.speed = speed; this.animation = animation;
    }
    public boolean isEnabled() { return enabled; }
    public int getArgb() { return argb; }
    public float getSpeed() { return speed; }
    public GlintAnimation getAnimation() { return animation; }
}
