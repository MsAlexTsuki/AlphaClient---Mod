package com.alpharip.staffmod.prototypes.attackindicator;
public final class AttackIndicatorSnapshot {
 private final boolean valid;private final float strength;private final int percent;private final long timestamp;
 private AttackIndicatorSnapshot(boolean v,float s,int pc,long t){valid=v;strength=s;percent=pc;timestamp=t;}
 public static AttackIndicatorSnapshot valid(float s,int pc,long t){return new AttackIndicatorSnapshot(true,s,Math.max(0,Math.min(100,pc)),t);}
 public static AttackIndicatorSnapshot invalid(long t){return new AttackIndicatorSnapshot(false,0.0F,0,t);}
 public boolean isValid(){return valid;}public float getStrength(){return strength;}public int getPercent(){return percent;}public long getTimestamp(){return timestamp;}public boolean isReady(){return valid&&percent==100;}
}