package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.time.LocalDate;import java.util.Collections;import java.util.HashSet;import java.util.List;import java.util.Set;
/** Applies validated caller-supplied kill/death observations to daily records. */
public final class DailyKillStreakService{
 private final KillStreakSettings settings;private final KillStreakRepository repository;private final KillStreakHistory history;private final KillStreakEventLog log;private final KillStreakDateProvider dates;private final KillStreakAnalytics analytics=new KillStreakAnalytics();
 public DailyKillStreakService(KillStreakSettings s,KillStreakRepository r,KillStreakHistory h,KillStreakEventLog l,KillStreakDateProvider d){if(s==null||r==null||h==null||l==null||d==null)throw new IllegalArgumentException("Dependencies required");settings=s;repository=r;history=h;log=l;dates=d;}
 public synchronized KillStreakResult recordKill(String id){return record(id,dates.currentDate(),System.currentTimeMillis(),KillStreakRecord.Action.KILL);}
 public synchronized KillStreakResult recordDeath(String id){return record(id,dates.currentDate(),System.currentTimeMillis(),KillStreakRecord.Action.DEATH);}
 public synchronized KillStreakResult recordKill(String id,LocalDate day,long time){return record(id,day,time,KillStreakRecord.Action.KILL);}
 public synchronized KillStreakResult recordDeath(String id,LocalDate day,long time){return record(id,day,time,KillStreakRecord.Action.DEATH);}
 private KillStreakResult record(String raw,LocalDate day,long time,KillStreakRecord.Action action){
  KillStreakValidationResult v=KillStreakValidator.validate(raw,day,time);if(!v.isValid()){log.add(new KillStreakEvent(KillStreakEventType.INPUT_REJECTED,raw,"Invalid event input",Math.max(0,time)));return new KillStreakResult(KillStreakResultCode.INVALID_INPUT,"Invalid event input.",null);}
  String id=raw.trim();DailyKillStreak old=repository.find(id,day);Set<String> subjects=new HashSet<String>();for(DailyKillStreak d:repository.findAll())subjects.add(d.getSubjectId());
  if(old==null&&!subjects.contains(id)&&subjects.size()>=settings.getMaxSubjects())return new KillStreakResult(KillStreakResultCode.SUBJECT_LIMIT_REACHED,"Subject limit reached.",null);
  KillStreakSession s=new KillStreakSession(id,day,old);if(action==KillStreakRecord.Action.KILL){s.current++;s.kills++;s.best=Math.max(s.best,s.current);}else{s.current=0;s.deaths++;}
  s.updatedAt=time;DailyKillStreak snapshot=s.snapshot(time);repository.save(snapshot);history.add(new KillStreakRecord(id,day,action,s.current,s.best,time));
  log.add(new KillStreakEvent(action==KillStreakRecord.Action.KILL?KillStreakEventType.KILL_RECORDED:KillStreakEventType.DEATH_RECORDED,id,action.name(),time));
  return new KillStreakResult(KillStreakResultCode.ACCEPTED,"Event recorded.",snapshot);
 }
 public synchronized DailyKillStreak getDay(String id,LocalDate day){return id==null||day==null?null:repository.find(id.trim(),day);}
 public synchronized KillStreakSnapshot snapshot(String id){if(id==null||id.trim().isEmpty())return new KillStreakSnapshot("",Collections.<DailyKillStreak>emptyList(),analytics.calculate(Collections.<DailyKillStreak>emptyList()));List<DailyKillStreak> days=repository.findBySubject(id.trim());return new KillStreakSnapshot(id.trim(),days,analytics.calculate(days));}
 public synchronized boolean clearDay(String id,LocalDate day){if(id==null||day==null)return false;boolean removed=repository.remove(id.trim(),day);if(removed)log.add(new KillStreakEvent(KillStreakEventType.DAY_CLEARED,id.trim(),"Daily record cleared",System.currentTimeMillis()));return removed;}
 public KillStreakRepository getRepository(){return repository;}public KillStreakHistory getHistory(){return history;}public KillStreakEventLog getEventLog(){return log;}
}