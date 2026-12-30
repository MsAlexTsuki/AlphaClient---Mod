package com.alpharip.staffmod.averagecombatcps;
import java.util.List;
/** Rejects invalid samples and settings before calculations are performed. */
public final class CombatCpsValidator{
 public CombatCpsValidation validate(List<CombatCpsSample> samples,CombatCpsSettings settings){
  if(samples==null)return new CombatCpsValidation(false,"Sample list must not be null.");
  if(settings==null)return new CombatCpsValidation(false,"Settings must not be null.");
  if(settings.getMinimumDurationMillis()<0)return new CombatCpsValidation(false,"Minimum duration must not be negative.");
  if(settings.getMinimumSessions()<1)return new CombatCpsValidation(false,"Minimum sessions must be at least one.");
  if(settings.getHistoryLimit()<0)return new CombatCpsValidation(false,"History limit must not be negative.");
  for(int i=0;i<samples.size();i++){CombatCpsSample s=samples.get(i);if(s==null)return new CombatCpsValidation(false,"Sample "+i+" is null.");if(s.getClickCount()<0)return new CombatCpsValidation(false,"Sample "+i+" has a negative click count.");if(s.getDurationMillis()<0)return new CombatCpsValidation(false,"Sample "+i+" has a negative duration.");}
  return new CombatCpsValidation(true,"Valid combat CPS samples.");
 }
}