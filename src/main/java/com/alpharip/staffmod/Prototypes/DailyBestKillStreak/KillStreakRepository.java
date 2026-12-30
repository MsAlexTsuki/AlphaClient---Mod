package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.time.LocalDate;import java.util.List;
public interface KillStreakRepository {
 DailyKillStreak find(String subjectId,LocalDate date);boolean save(DailyKillStreak value);
 List<DailyKillStreak> findBySubject(String subjectId);List<DailyKillStreak> findAll();
 boolean remove(String subjectId,LocalDate date);void clear();
}
