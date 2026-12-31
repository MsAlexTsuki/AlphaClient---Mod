package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.util.*;
/** Compatibility facade preserving original metadata, Member fields, and public methods. */
public final class TeamRosterOverview {
 public static final String NAME="Team Roster Overview",CATEGORY="Management",STATUS="NEW",REQUIRED_ACCESS="Unconfirmed";
 public static final class Member {
  public final String id,name,team,role;
  private Member(String i,String n,String t,String r){id=i;name=n;team=t;role=r;}
 }
 private final TeamRosterRepository repository=new InMemoryTeamRosterRepository();
 private final TeamRosterConfig config=new TeamRosterConfig();
 public synchronized void put(String id,String name,String team,String role){repository.put(new TeamRosterMember(id,name,team,role));}
 public synchronized List<Member> byTeam(String team){
  String selected=TeamRosterValidator.required(team,"team");List<Member> out=new ArrayList<Member>();
  for(TeamRosterMember m:repository.snapshot())if(m.getTeam().equalsIgnoreCase(selected))out.add(copy(m));
  return Collections.unmodifiableList(out);
 }
 public synchronized List<Member> snapshot(){List<Member> out=new ArrayList<Member>();for(TeamRosterMember m:repository.snapshot())out.add(copy(m));return Collections.unmodifiableList(out);}
 private Member copy(TeamRosterMember m){return new Member(m.getId(),m.getName(),m.getTeam(),m.getRole());}
 public TeamRosterConfig getConfig(){return config;}
 public TeamRosterService createService(){return new TeamRosterService(repository,config,new TeamRosterSearch(),new TeamRosterStorage());}
 public TeamRosterController createController(TeamRosterAccess access){return new TeamRosterController(createService(),access);}
}
