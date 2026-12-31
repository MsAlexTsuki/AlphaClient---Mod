package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.util.*;
public final class TeamRosterSnapshot {
 private final List<TeamRosterMember> members;private final TeamRosterStats stats;
 public TeamRosterSnapshot(List<TeamRosterMember> source){
  List<TeamRosterMember> copy=new ArrayList<TeamRosterMember>(source);
  members=Collections.unmodifiableList(copy);stats=new TeamRosterStats(copy);
 }
 public List<TeamRosterMember> getMembers(){return members;} public TeamRosterStats getStats(){return stats;}
}
