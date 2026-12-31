package com.alpharip.staffmod.prototypes.attackindicator;
public final class AttackIndicatorMod {
 private final AttackIndicatorSettings settings; private final AttackIndicatorService service;
 public AttackIndicatorMod(){this(new AttackIndicatorSettings());}
 public AttackIndicatorMod(AttackIndicatorSettings s){if(s==null)throw new IllegalArgumentException("settings required");settings=s;service=new AttackIndicatorService(s,new AttackIndicatorCalculator(),new AttackIndicatorVisibilityPolicy(),new AttackIndicatorHistory(120),new SystemAttackIndicatorClock());}
 public AttackIndicatorResult update(float strength,boolean player,boolean fontRenderer,boolean enabled,boolean unlocked,boolean debug){return service.update(strength,player,fontRenderer,enabled,unlocked,debug);}
 public AttackIndicatorSettings getSettings(){return settings;} public AttackIndicatorService getService(){return service;}
}