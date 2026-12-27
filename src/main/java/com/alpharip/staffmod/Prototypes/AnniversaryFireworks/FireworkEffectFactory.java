package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

import java.util.*;
public final class FireworkEffectFactory {
 private final Random random;
 public FireworkEffectFactory(){this(new Random());}
 public FireworkEffectFactory(Random random){if(random==null)throw new IllegalArgumentException("random required");this.random=random;}
 public FireworkBurst create(AnniversaryDateEntry entry,double x,double y,double z,FireworkPattern pattern,int count){
  if(entry==null||pattern==null||count<1||count>256)throw new IllegalArgumentException("invalid burst request");
  List<FireworkParticle> particles=new ArrayList<FireworkParticle>();
  for(int i=0;i<count;i++){
   double angle=2.0D*Math.PI*i/count,jitter=random.nextDouble()*0.18D;
   double horizontal=pattern==FireworkPattern.FOUNTAIN?0.025D+jitter:pattern==FireworkPattern.RING?0.10D+jitter:0.04D+jitter;
   double vx=Math.cos(angle)*horizontal,vz=Math.sin(angle)*horizontal;
   double vy=pattern==FireworkPattern.FOUNTAIN?0.12D+random.nextDouble()*0.12D:0.045D+random.nextDouble()*0.12D;
   if(pattern==FireworkPattern.STARBURST){vx+=(random.nextDouble()-0.5D)*0.07D;vz+=(random.nextDouble()-0.5D)*0.07D;}
   FireworkColor color=new FireworkColor(random.nextFloat(),random.nextFloat(),random.nextFloat());
   particles.add(new FireworkParticle(x,y+1.0D,z,vx,vy,vz,color,35+random.nextInt(36)));
  }
  return new FireworkBurst(entry.getId(),pattern,particles);
 }
}
