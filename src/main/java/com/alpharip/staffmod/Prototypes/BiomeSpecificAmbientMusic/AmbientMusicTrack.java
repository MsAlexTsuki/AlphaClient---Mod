package com.alpharip.staffmod.Prototypes.BiomeSpecificAmbientMusic;
/** Immutable description of a configured ambient track; no audio is loaded or played. */
public final class AmbientMusicTrack {
 private final String id,resource,displayName;
 private final int weight;
 public AmbientMusicTrack(String id,String resource,String displayName,int weight){this.id=id;this.resource=resource;this.displayName=displayName;this.weight=weight;}
 public String getId(){return id;}public String getResource(){return resource;}public String getDisplayName(){return displayName;}public int getWeight(){return weight;}
}