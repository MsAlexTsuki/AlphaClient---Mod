package com.alpharip.staffmod.Prototypes.BiomeSpecificAmbientMusic;
import java.util.*;
/** Immutable configuration snapshot for inspection and persistence boundaries. */
public final class BiomeMusicSnapshot {private final BiomeMusicConfig config;private final Map<String,BiomeMusicProfile> profiles;private final long revision;
 public BiomeMusicSnapshot(BiomeMusicConfig config,Map<String,BiomeMusicProfile> profiles,long revision){this.config=config;this.profiles=Collections.unmodifiableMap(new LinkedHashMap<String,BiomeMusicProfile>(profiles));this.revision=revision;}
 public BiomeMusicConfig getConfig(){return config;}public Map<String,BiomeMusicProfile> getProfiles(){return profiles;}public long getRevision(){return revision;}public BiomeMusicProfile getProfile(String id){return profiles.get(id);}
}