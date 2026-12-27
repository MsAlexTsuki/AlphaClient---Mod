package com.alpharip.staffmod.Prototypes.AppealEscalation;
public final class AppealEscalationSettings {
 private boolean enabled=true;private int maxReasonLength=3000,maxNoteLength=2000,maxResults=500;
 public synchronized boolean isEnabled(){return enabled;}public synchronized void setEnabled(boolean v){enabled=v;}
 public synchronized int getMaxReasonLength(){return maxReasonLength;}public synchronized void setMaxReasonLength(int v){if(v<1||v>12000)throw new IllegalArgumentException("Invalid reason limit");maxReasonLength=v;}
 public synchronized int getMaxNoteLength(){return maxNoteLength;}public synchronized void setMaxNoteLength(int v){if(v<1||v>8000)throw new IllegalArgumentException("Invalid note limit");maxNoteLength=v;}
 public synchronized int getMaxResults(){return maxResults;}public synchronized void setMaxResults(int v){if(v<1||v>5000)throw new IllegalArgumentException("Invalid result limit");maxResults=v;}
}
