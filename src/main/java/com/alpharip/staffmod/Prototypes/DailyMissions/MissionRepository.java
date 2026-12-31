package com.alpharip.staffmod.Prototypes.DailyMissions;
import java.util.List;
public interface MissionRepository {
 boolean saveDefinition(MissionDefinition definition); MissionDefinition findDefinition(String id); List<MissionDefinition> definitions();
 MissionProgress findProgress(String id,String dayKey); void saveProgress(MissionProgress progress); List<MissionProgress> progressForDay(String dayKey); void clearProgressForDay(String dayKey);
}