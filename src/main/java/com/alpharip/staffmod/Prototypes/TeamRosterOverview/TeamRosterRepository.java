package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.util.List;
public interface TeamRosterRepository {
 void put(TeamRosterMember member);boolean remove(String id);TeamRosterMember get(String id);
 List<TeamRosterMember> snapshot();void replaceAll(List<TeamRosterMember> members);
}
