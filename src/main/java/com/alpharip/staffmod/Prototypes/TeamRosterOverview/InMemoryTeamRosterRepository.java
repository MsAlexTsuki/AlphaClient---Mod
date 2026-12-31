package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.util.*;
public final class InMemoryTeamRosterRepository implements TeamRosterRepository {
 private final Map<String,TeamRosterMember> members=new LinkedHashMap<String,TeamRosterMember>();
 public synchronized void put(TeamRosterMember m){if(m==null)throw new IllegalArgumentException("member");members.put(m.getId(),m);}
 public synchronized boolean remove(String id){return members.remove(TeamRosterValidator.required(id,"id"))!=null;}
 public synchronized TeamRosterMember get(String id){return members.get(TeamRosterValidator.required(id,"id"));}
 public synchronized List<TeamRosterMember> snapshot(){return new ArrayList<TeamRosterMember>(members.values());}
 public synchronized void replaceAll(List<TeamRosterMember> source){
  if(source==null)throw new IllegalArgumentException("members");Map<String,TeamRosterMember> next=new LinkedHashMap<String,TeamRosterMember>();
  for(TeamRosterMember m:source){if(m==null)throw new IllegalArgumentException("member");next.put(m.getId(),m);}
  members.clear();members.putAll(next);
 }
}
