package com.alpharip.staffmod.Prototypes.DailyMissions;

/** Immutable mission definition. Targets and IDs are supplied by the caller. */
public final class MissionDefinition {
 private final String id,title,description; private final int target; private final boolean enabled;
 public MissionDefinition(String id,String title,String description,int target,boolean enabled){
  if(blank(id)||blank(title)||target<1)throw new IllegalArgumentException("Valid id, title and positive target are required");
  this.id=id.trim();this.title=title.trim();this.description=description==null?"":description;this.target=target;this.enabled=enabled;
 }
 private static boolean blank(String s){return s==null||s.trim().isEmpty();}
 public String getId(){return id;} public String getTitle(){return title;} public String getDescription(){return description;} public int getTarget(){return target;} public boolean isEnabled(){return enabled;}
}