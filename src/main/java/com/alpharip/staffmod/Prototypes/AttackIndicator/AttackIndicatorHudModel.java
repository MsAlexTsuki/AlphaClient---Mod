package com.alpharip.staffmod.prototypes.attackindicator;
public final class AttackIndicatorHudModel {
 private final AttackIndicatorSettings settings;public AttackIndicatorHudModel(AttackIndicatorSettings s){if(s==null)throw new IllegalArgumentException("settings required");settings=s;}
 public int getX(){return settings.getX();}public int getY(){return settings.getY();}public boolean isEnabled(){return settings.isHudEnabled();}
 public String getText(AttackIndicatorResult r){return r==null||!r.isVisible()?"":r.getText();}
 public int getColor(AttackIndicatorResult r){return r==null?AttackIndicatorColor.HIDDEN.getArgb():r.getColor().getArgb();}
}