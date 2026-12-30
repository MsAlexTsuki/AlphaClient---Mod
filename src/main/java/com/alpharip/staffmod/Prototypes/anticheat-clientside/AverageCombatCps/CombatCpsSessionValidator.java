package com.alpharip.staffmod.averagecombatcps;
/** Validates externally supplied session identity and time bounds. */
public final class CombatCpsSessionValidator{
 public String validate(CombatCpsSession s){if(s==null)return "Session must not be null.";if(s.getId()==null||s.getId().trim().isEmpty())return "Session ID must not be blank.";if(s.getStartedAtMillis()<0||s.getEndedAtMillis()<s.getStartedAtMillis())return "Session time bounds are invalid.";if(s.getSample()==null)return "Session sample must not be null.";if(s.getElapsedMillis()!=s.getSample().getDurationMillis())return "Session elapsed time must match sample duration.";return null;}
}