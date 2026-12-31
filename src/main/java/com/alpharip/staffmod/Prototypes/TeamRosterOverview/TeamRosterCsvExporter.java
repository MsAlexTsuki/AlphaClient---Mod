package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.util.List;
public final class TeamRosterCsvExporter {
 public String export(List<TeamRosterMember> members){
  if(members==null)throw new IllegalArgumentException("members");StringBuilder b=new StringBuilder("id,name,team,role\r\n");
  for(TeamRosterMember m:members)b.append(cell(m.getId())).append(',').append(cell(m.getName())).append(',')
   .append(cell(m.getTeam())).append(',').append(cell(m.getRole())).append("\r\n");
  return b.toString();
 }
 private String cell(String v){return "\""+v.replace("\"","\"\"")+"\"";}
}
