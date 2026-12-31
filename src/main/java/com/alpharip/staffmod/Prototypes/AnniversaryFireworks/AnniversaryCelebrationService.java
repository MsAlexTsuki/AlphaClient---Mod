package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

import java.time.LocalDate;
import java.util.*;
public final class AnniversaryCelebrationService {
 private final FireworkEffectFactory factory; private final AnniversaryEventHistory history;
 public AnniversaryCelebrationService(){this(new FireworkEffectFactory(),new AnniversaryEventHistory());}
 public AnniversaryCelebrationService(FireworkEffectFactory factory,AnniversaryEventHistory history){
  if(factory==null||history==null)throw new IllegalArgumentException("dependencies required");this.factory=factory;this.history=history;
 }
 public synchronized AnniversaryCelebrationResult celebrate(AnniversaryDateRegistry registry,AnniversaryFireworksSettings settings,
  LocalDate date,double x,double y,double z,FireworkParticleSink sink){
  if(registry==null||settings==null||date==null||sink==null)return result(AnniversaryCelebrationResult.Status.INVALID_INPUT,null,0);
  if(!settings.isEnabled())return result(AnniversaryCelebrationResult.Status.DISABLED,null,0);
  List<AnniversaryDateEntry> matches=registry.findMatches(date);
  if(matches.isEmpty())return result(AnniversaryCelebrationResult.Status.NO_MATCH,null,0);
  List<String> emitted=new ArrayList<String>();int count=0;
  for(AnniversaryDateEntry e:matches){
   if(history.hasCelebrated(e.getId(),date))continue;
   FireworkBurst burst=factory.create(e,x,y,z,settings.getPattern(),settings.getParticlesPerBurst());
   for(FireworkParticle particle:burst.getParticles()){sink.spawn(particle);count++;}
   history.markCelebrated(e.getId(),date);emitted.add(e.getId());
  }
  if(emitted.isEmpty())return result(AnniversaryCelebrationResult.Status.ALREADY_CELEBRATED,null,0);
  return result(AnniversaryCelebrationResult.Status.EMITTED,emitted,count);
 }
 public AnniversaryEventHistory getHistory(){return history;}
 private static AnniversaryCelebrationResult result(AnniversaryCelebrationResult.Status s,List<String> ids,int n){return new AnniversaryCelebrationResult(s,ids==null?new ArrayList<String>():ids,n);}
}
