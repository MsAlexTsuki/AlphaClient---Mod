package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.util.*;
public final class TeamRosterStats {
 private final int totalMembers; private final Map<String,Integer> membersByTeam;
 public TeamRosterStats(Iterable<TeamRosterMember> members){
  Map<String,Integer> counts=new TreeMap<String,Integer>(String.CASE_INSENSITIVE_ORDER);int total=0;
  for(TeamRosterMember m:members){if(m==null)continue;total++;Integer n=counts.get(m.getTeam());counts.put(m.getTeam(),n==null?1:n+1);}
  totalMembers=total;membersByTeam=Collections.unmodifiableMap(counts);
 }
 public int getTotalMembers(){return totalMembers;} public int getTeamCount(){return membersByTeam.size();}
 public Map<String,Integer> getMembersByTeam(){return membersByTeam;}
}
