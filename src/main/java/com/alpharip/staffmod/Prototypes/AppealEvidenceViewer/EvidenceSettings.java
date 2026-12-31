package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
public final class EvidenceSettings {
 private boolean enabled=true;private int maxLabelLength=160,maxReferenceLength=2048,maxDescriptionLength=3000,maxNoteLength=2000,maxResults=500;
 public synchronized boolean isEnabled(){return enabled;}public synchronized void setEnabled(boolean v){enabled=v;}
 public synchronized int getMaxLabelLength(){return maxLabelLength;}public synchronized int getMaxReferenceLength(){return maxReferenceLength;}
 public synchronized int getMaxDescriptionLength(){return maxDescriptionLength;}public synchronized int getMaxNoteLength(){return maxNoteLength;}public synchronized int getMaxResults(){return maxResults;}
 public synchronized void setLimits(int label,int reference,int description,int note,int results){
  if(label<1||label>512||reference<1||reference>8192||description<1||description>12000||note<1||note>8000||results<1||results>5000)throw new IllegalArgumentException("Invalid evidence limits");
  maxLabelLength=label;maxReferenceLength=reference;maxDescriptionLength=description;maxNoteLength=note;maxResults=results;
 }
}
