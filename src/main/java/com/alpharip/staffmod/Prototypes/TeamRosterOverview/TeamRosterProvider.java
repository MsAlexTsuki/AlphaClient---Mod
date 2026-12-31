package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.util.List;
/** Explicit data-source boundary. Team and role are supplied, never inferred. */
public interface TeamRosterProvider {List<TeamRosterMember> loadMembers() throws Exception;}
