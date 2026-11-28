package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.util.*;
public final class TeamRosterSearch {
 public List<TeamRosterMember> search(List<TeamRosterMember> source,TeamRosterQuery query){
  if(source==null)throw new IllegalArgumentException("source");TeamRosterQuery q=query==null?TeamRosterQuery.all():query;
  String text=q.getText().toLowerCase(Locale.ROOT),team=q.getTeam().toLowerCase(Locale.ROOT);
  List<TeamRosterMember> out=new ArrayList<TeamRosterMember>();
  for(TeamRosterMember m:source){if(m==null)continue;
   if(!team.isEmpty()&&!m.getTeam().toLowerCase(Locale.ROOT).equals(team))continue;
   if(!text.isEmpty()&&!has(m.getId(),text)&&!has(m.getName(),text)&&!has(m.getTeam(),text)&&!has(m.getRole(),text))continue;
   out.add(m);}
  final TeamRosterSort sort=q.getSort();
  Collections.sort(out,new Comparator<TeamRosterMember>(){public int compare(TeamRosterMember a,TeamRosterMember b){
   String x=sort==TeamRosterSort.TEAM?a.getTeam():sort==TeamRosterSort.ROLE?a.getRole():a.getName();
   String y=sort==TeamRosterSort.TEAM?b.getTeam():sort==TeamRosterSort.ROLE?b.getRole():b.getName();
   int c=String.CASE_INSENSITIVE_ORDER.compare(x,y);return c!=0?c:String.CASE_INSENSITIVE_ORDER.compare(a.getName(),b.getName());
  }});
  return Collections.unmodifiableList(out);
 }
 private boolean has(String value,String query){return value.toLowerCase(Locale.ROOT).contains(query);}
}
