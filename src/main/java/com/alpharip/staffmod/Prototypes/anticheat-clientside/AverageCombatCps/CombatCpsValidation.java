package com.alpharip.staffmod.averagecombatcps;
/** Immutable validation outcome. */
public final class CombatCpsValidation{
 private final boolean valid;private final String message;
 public CombatCpsValidation(boolean valid,String message){this.valid=valid;this.message=message==null?"":message;}
 public boolean isValid(){return valid;}public String getMessage(){return message;}
}