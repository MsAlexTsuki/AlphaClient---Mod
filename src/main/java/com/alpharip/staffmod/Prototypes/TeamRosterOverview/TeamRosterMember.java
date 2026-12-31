package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
public final class TeamRosterMember {
 private final String id,name,team,role;
 public TeamRosterMember(String id,String name,String team,String role){
  this.id=TeamRosterValidator.required(id,"id");this.name=TeamRosterValidator.required(name,"name");
  this.team=TeamRosterValidator.required(team,"team");this.role=TeamRosterValidator.required(role,"role");
 }
 public String getId(){return id;} public String getName(){return name;}
 public String getTeam(){return team;} public String getRole(){return role;}
 @Override public boolean equals(Object o){return o instanceof TeamRosterMember&&id.equals(((TeamRosterMember)o).id);}
 @Override public int hashCode(){return id.hashCode();}
}
