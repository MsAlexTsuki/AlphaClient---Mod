package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.nio.file.Path;import java.util.List;
/** Local roster operations; authorization is applied by TeamRosterController. */
public final class TeamRosterService {
 private final TeamRosterRepository repository;private final TeamRosterConfig config;
 private final TeamRosterSearch search;private final TeamRosterStorage storage;
 public TeamRosterService(TeamRosterRepository r,TeamRosterConfig c,TeamRosterSearch s,TeamRosterStorage st){
  if(r==null||c==null||s==null||st==null)throw new IllegalArgumentException("dependencies");
  repository=r;config=c;search=s;storage=st;
 }
 public TeamRosterSnapshot snapshot(){return new TeamRosterSnapshot(repository.snapshot());}
 public List<TeamRosterMember> search(TeamRosterQuery q){return search.search(repository.snapshot(),q);}
 public void put(TeamRosterMember m){if(!config.isEnabled())throw new IllegalStateException("Roster disabled");repository.put(m);}
 public boolean remove(String id){if(!config.isEnabled())throw new IllegalStateException("Roster disabled");return repository.remove(id);}
 public void load(Path path)throws TeamRosterStorageException{repository.replaceAll(storage.load(path));}
 public void save(Path path)throws TeamRosterStorageException{storage.save(path,repository.snapshot());}
 public TeamRosterConfig getConfig(){return config;}
}
