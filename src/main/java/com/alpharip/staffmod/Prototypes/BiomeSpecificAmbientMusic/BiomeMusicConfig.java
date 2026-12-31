package com.alpharip.staffmod.Prototypes.BiomeSpecificAmbientMusic;
/** Global settings for biome ambient music. */
public final class BiomeMusicConfig {
 private final boolean enabled;private final float masterVolume;private final long selectionSeed;
 public BiomeMusicConfig(boolean enabled,float masterVolume,long selectionSeed){this.enabled=enabled;this.masterVolume=masterVolume;this.selectionSeed=selectionSeed;}
 public boolean isEnabled(){return enabled;}public float getMasterVolume(){return masterVolume;}public long getSelectionSeed(){return selectionSeed;}
 public static BiomeMusicConfig defaults(){return new BiomeMusicConfig(true,1.0F,0L);}
}