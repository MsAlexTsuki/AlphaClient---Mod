package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.util.List;
/** Explicit import only; no provider is polled automatically. */
public final class TeamRosterImporter {
 public TeamRosterImportResult importFrom(TeamRosterProvider provider,TeamRosterController controller)throws Exception{
  if(provider==null||controller==null)throw new IllegalArgumentException("dependencies");
  List<TeamRosterMember> members=provider.loadMembers();if(members==null)throw new IllegalStateException("Provider returned null");
  int count=0;for(TeamRosterMember m:members){controller.addOrUpdate(m);count++;}
  return new TeamRosterImportResult(members.size(),count);
 }
}
