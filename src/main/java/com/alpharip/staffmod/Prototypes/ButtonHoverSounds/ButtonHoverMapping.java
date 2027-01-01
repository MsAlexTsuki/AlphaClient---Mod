package com.alpharip.staffmod.buttonhoversounds;

/** Immutable sound mapping for a semantic button category. */
public final class ButtonHoverMapping {
 private final ButtonHoverCategory category;private final String soundId;private final float volumeMultiplier,pitch;
 public ButtonHoverMapping(ButtonHoverCategory c,String id,float volume,float pitch){if(c==null||id==null||id.trim().isEmpty())throw new IllegalArgumentException("Category and sound ID required");if(!finite(volume)||volume<0F||volume>1F)throw new IllegalArgumentException("Volume multiplier must be 0..1");if(!finite(pitch)||pitch<0.5F||pitch>2F)throw new IllegalArgumentException("Pitch must be 0.5..2");category=c;soundId=id.trim();volumeMultiplier=volume;this.pitch=pitch;}
 public ButtonHoverCategory getCategory(){return category;}public String getSoundId(){return soundId;}public float getVolumeMultiplier(){return volumeMultiplier;}public float getPitch(){return pitch;}
 private static boolean finite(float v){return !Float.isNaN(v)&&!Float.isInfinite(v);}
}
