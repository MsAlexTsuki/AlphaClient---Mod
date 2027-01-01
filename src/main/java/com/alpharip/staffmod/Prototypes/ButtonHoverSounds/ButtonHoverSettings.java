package com.alpharip.staffmod.buttonhoversounds;

/** Immutable global hover-audio settings. */
public final class ButtonHoverSettings {
 private final boolean enabled;private final float volume;private final long cooldownMillis;
 public ButtonHoverSettings(boolean enabled,float volume,long cooldown){if(Float.isNaN(volume)||Float.isInfinite(volume)||volume<0F||volume>1F)throw new IllegalArgumentException("Volume must be 0..1");if(cooldown<0L||cooldown>10000L)throw new IllegalArgumentException("Cooldown must be 0..10000 ms");this.enabled=enabled;this.volume=volume;cooldownMillis=cooldown;}
 public static ButtonHoverSettings defaults(){return new ButtonHoverSettings(true,1F,80L);}public boolean isEnabled(){return enabled;}public float getVolume(){return volume;}public long getCooldownMillis(){return cooldownMillis;}
 public ButtonHoverSettings withEnabled(boolean v){return new ButtonHoverSettings(v,volume,cooldownMillis);}public ButtonHoverSettings withVolume(float v){return new ButtonHoverSettings(enabled,v,cooldownMillis);}public ButtonHoverSettings withCooldown(long v){return new ButtonHoverSettings(enabled,volume,v);}
}
