package com.alpharip.staffmod.Prototypes.BiomeSpecificAmbientMusic;
import java.util.*;
/** Immutable music configuration for one biome identifier. */
public final class BiomeMusicProfile {
 private final String biomeId;private final List<AmbientMusicTrack> tracks;private final boolean enabled;private final float volume;
 public BiomeMusicProfile(String biomeId,List<AmbientMusicTrack> tracks,boolean enabled,float volume){this.biomeId=biomeId;this.tracks=Collections.unmodifiableList(new ArrayList<AmbientMusicTrack>(tracks));this.enabled=enabled;this.volume=volume;}
 public String getBiomeId(){return biomeId;}public List<AmbientMusicTrack> getTracks(){return tracks;}public boolean isEnabled(){return enabled;}public float getVolume(){return volume;}
}