package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

import java.util.*;
public final class AnniversaryCelebrationResult {
 public enum Status { DISABLED, NO_MATCH, ALREADY_CELEBRATED, EMITTED, INVALID_INPUT }
 private final Status status; private final List<String> anniversaryIds; private final int particlesSubmitted;
 public AnniversaryCelebrationResult(Status status,List<String> ids,int count){
  if(status==null||ids==null||count<0)throw new IllegalArgumentException("invalid result");
  this.status=status;anniversaryIds=Collections.unmodifiableList(new ArrayList<String>(ids));particlesSubmitted=count;
 }
 public Status getStatus(){return status;} public List<String> getAnniversaryIds(){return anniversaryIds;} public int getParticlesSubmitted(){return particlesSubmitted;}
}
