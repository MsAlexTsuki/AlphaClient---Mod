package com.alpharip.staffmod.prototypes.dailybestkillstreak;
public final class DailyBestKillStreakPrototype {
 private final KillStreakSettings settings; private final KillStreakRepository repository;
 private final KillStreakHistory history; private final KillStreakEventLog eventLog; private final DailyKillStreakService service;
 public DailyBestKillStreakPrototype(){this(KillStreakSettings.defaults());}
 public DailyBestKillStreakPrototype(KillStreakSettings settings){
  if(settings==null)throw new IllegalArgumentException("settings");
  this.settings=settings;repository=new InMemoryKillStreakRepository();
  history=new InMemoryKillStreakHistory(settings.getHistoryLimit());
  eventLog=new KillStreakEventLog(settings.getEventLogLimit());
  service=new DailyKillStreakService(settings,repository,history,eventLog,new SystemKillStreakDateProvider());
 }
 public KillStreakSettings getSettings(){return settings;} public KillStreakRepository getRepository(){return repository;}
 public KillStreakHistory getHistory(){return history;} public KillStreakEventLog getEventLog(){return eventLog;}
 public DailyKillStreakService getService(){return service;}
}
