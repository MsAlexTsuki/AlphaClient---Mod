package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
public final class TeamRosterQuery {
 private final String text,team; private final TeamRosterSort sort;
 public TeamRosterQuery(String text,String team,TeamRosterSort sort){
  this.text=text==null?"":text.trim();this.team=team==null?"":team.trim();
  this.sort=sort==null?TeamRosterSort.NAME:sort;
 }
 public static TeamRosterQuery all(){return new TeamRosterQuery("","",TeamRosterSort.NAME);}
 public String getText(){return text;} public String getTeam(){return team;} public TeamRosterSort getSort(){return sort;}
}
