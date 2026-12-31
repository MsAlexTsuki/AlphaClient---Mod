package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.nio.file.Path;import java.util.List;
/** Permission-gated controller for future StaffMods UI and integration. */
public final class TeamRosterController {
 private final TeamRosterService service;private final TeamRosterAccess access;
 public TeamRosterController(TeamRosterService s,TeamRosterAccess a){if(s==null||a==null)throw new IllegalArgumentException("dependencies");service=s;access=a;}
 public TeamRosterSnapshot getSnapshot(){view();return service.snapshot();}
 public List<TeamRosterMember> search(TeamRosterQuery q){view();return service.search(q);}
 public void addOrUpdate(TeamRosterMember m){manage();service.put(m);}
 public boolean remove(String id){manage();return service.remove(id);}
 public void load(Path p)throws TeamRosterStorageException{manage();service.load(p);}
 public void save(Path p)throws TeamRosterStorageException{manage();service.save(p);}
 private void view(){if(!access.canViewRoster())throw new SecurityException("Roster view permission required");}
 private void manage(){if(!access.canManageRoster())throw new SecurityException("Roster management permission required");}
}
