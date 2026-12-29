package com.alpharip.staffmod.prototypes.attackindicator;
public final class AttackIndicatorResult {
 private final AttackIndicatorSnapshot snapshot;private final boolean visible;private final String text;private final AttackIndicatorColor color;
 public AttackIndicatorResult(AttackIndicatorSnapshot s,boolean v,String t,AttackIndicatorColor c){snapshot=s;visible=v;text=t==null?"":t;color=c==null?AttackIndicatorColor.HIDDEN:c;}
 public AttackIndicatorSnapshot getSnapshot(){return snapshot;}public boolean isVisible(){return visible;}public String getText(){return text;}public AttackIndicatorColor getColor(){return color;}
}