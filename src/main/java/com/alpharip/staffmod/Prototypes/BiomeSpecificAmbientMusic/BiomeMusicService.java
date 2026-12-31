package com.alpharip.staffmod.Prototypes.BiomeSpecificAmbientMusic;
import java.util.*;
/** Caller-driven configuration service. It resolves a track choice but never starts audio playback. */
public final class BiomeMusicService {
 private final BiomeMusicStore store;private final BiomeMusicValidator validator=new BiomeMusicValidator();private final BiomeMusicSelector selector=new BiomeMusicSelector();private BiomeMusicConfig config=BiomeMusicConfig.defaults();private final Map<String,BiomeMusicProfile> profiles=new LinkedHashMap<String,BiomeMusicProfile>();private long revision;
 public BiomeMusicService(BiomeMusicStore store){if(store==null)throw new IllegalArgumentException("store required");this.store=store;store.save(snapshot());}
 public synchronized BiomeMusicResult configure(BiomeMusicConfig next){if(next==null)return result(false,"CONFIG_REQUIRED",validator.validate(null,null));if(!validConfig(next))return result(false,"CONFIG_INVALID",validator.validate(next,new BiomeMusicProfile("validation",Collections.<AmbientMusicTrack>emptyList(),true,1.0F)));config=next;revision++;return result(true,"OK",validator.validate(config,new BiomeMusicProfile("validation",Collections.<AmbientMusicTrack>emptyList(),true,1.0F)));}
 public synchronized BiomeMusicResult putProfile(BiomeMusicProfile profile){BiomeMusicValidation v=validator.validate(config,profile);if(!v.isValid())return result(false,"VALIDATION_FAILED",v);profiles.put(profile.getBiomeId(),profile);revision++;return result(true,"OK",v);}
 public synchronized BiomeMusicResult removeProfile(String biomeId){if(!profiles.containsKey(biomeId))return result(false,"PROFILE_NOT_FOUND",null);profiles.remove(biomeId);revision++;return result(true,"OK",null);}
 public synchronized AmbientMusicTrack resolve(String biomeId,long seed){if(!config.isEnabled())return null;BiomeMusicProfile profile=profiles.get(biomeId);if(profile==null||!profile.isEnabled())return null;return selector.select(profile,seed^config.getSelectionSeed());}
 public synchronized BiomeMusicSnapshot snapshot(){BiomeMusicSnapshot s=new BiomeMusicSnapshot(config,profiles,revision);store.save(s);return s;}
 public synchronized BiomeMusicSnapshot loadLatest(){return store.loadLatest();}
 private boolean validConfig(BiomeMusicConfig c){return !Float.isNaN(c.getMasterVolume())&&!Float.isInfinite(c.getMasterVolume())&&c.getMasterVolume()>=0&&c.getMasterVolume()<=1;}
 private BiomeMusicResult result(boolean ok,String code,BiomeMusicValidation v){return new BiomeMusicResult(ok,code,v,snapshot());}
}