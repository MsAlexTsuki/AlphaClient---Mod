package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

import java.util.*;
public final class FireworkBurst {
 private final String anniversaryId; private final FireworkPattern pattern; private final List<FireworkParticle> particles;
 public FireworkBurst(String id,FireworkPattern pattern,List<FireworkParticle> particles){
  if(id==null||pattern==null||particles==null)throw new IllegalArgumentException("burst data required");
  anniversaryId=id;this.pattern=pattern;this.particles=Collections.unmodifiableList(new ArrayList<FireworkParticle>(particles));
 }
 public String getAnniversaryId(){return anniversaryId;} public FireworkPattern getPattern(){return pattern;} public List<FireworkParticle> getParticles(){return particles;}
}
