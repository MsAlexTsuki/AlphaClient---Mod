package com.alpharip.staffmod.Prototypes.DailyMissions;

/** Composition root for the standalone Daily Missions prototype. */
public final class DailyMissionsPrototype {
 private final MissionSettings settings;
 private final MissionRepository repository;
 private final MissionHistory history;
 private final MissionEventLog eventLog;
 private final DailyMissionService service;
 public DailyMissionsPrototype(){this(new MissionSettings(),new InMemoryMissionRepository(),new InMemoryMissionHistory(250),new MissionEventLog(250),new SystemMissionDayProvider());}
 public DailyMissionsPrototype(MissionSettings settings,MissionRepository repository,MissionHistory history,MissionEventLog eventLog,MissionDayProvider dayProvider){
  if(settings==null||repository==null||history==null||eventLog==null||dayProvider==null)throw new IllegalArgumentException("Dependencies are required");
  this.settings=settings;this.repository=repository;this.history=history;this.eventLog=eventLog;
  this.service=new DailyMissionService(settings,repository,history,eventLog,dayProvider);
 }
 public MissionSettings getSettings(){return settings;} public MissionRepository getRepository(){return repository;}
 public MissionHistory getHistory(){return history;} public MissionEventLog getEventLog(){return eventLog;} public DailyMissionService getService(){return service;}
}