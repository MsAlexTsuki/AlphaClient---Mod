package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.util.List;
/** UI state assembled only through permission-checked controller calls. */
public final class TeamRosterGuiModel {
 private final List<TeamRosterMember> visibleMembers;private final TeamRosterStats stats;
 public TeamRosterGuiModel(TeamRosterController controller,TeamRosterQuery query){
  if(controller==null)throw new IllegalArgumentException("controller");
  TeamRosterSnapshot snapshot=controller.getSnapshot();visibleMembers=controller.search(query);stats=snapshot.getStats();
 }
 public List<TeamRosterMember> getVisibleMembers(){return visibleMembers;}public TeamRosterStats getStats(){return stats;}
}
