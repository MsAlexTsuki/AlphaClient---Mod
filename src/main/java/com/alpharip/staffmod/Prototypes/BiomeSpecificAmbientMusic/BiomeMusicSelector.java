package com.alpharip.staffmod.Prototypes.BiomeSpecificAmbientMusic;
import java.util.*;
/** Deterministic weighted selection; caller supplies biome ID and seed. */
public final class BiomeMusicSelector {
 public AmbientMusicTrack select(BiomeMusicProfile profile,long seed){if(profile==null||!profile.isEnabled()||profile.getTracks().isEmpty())return null;long total=0;for(AmbientMusicTrack t:profile.getTracks())if(t!=null&&t.getWeight()>0)total+=t.getWeight();if(total<=0)return null;long point=Math.floorMod(mix(seed),total);for(AmbientMusicTrack t:profile.getTracks()){if(t==null||t.getWeight()<=0)continue;if(point<t.getWeight())return t;point-=t.getWeight();}return null;}
 private long mix(long x){x^=(x>>>33);x*=0xff51afd7ed558ccdL;x^=(x>>>33);x*=0xc4ceb9fe1a85ec53L;x^=(x>>>33);return x;}
}