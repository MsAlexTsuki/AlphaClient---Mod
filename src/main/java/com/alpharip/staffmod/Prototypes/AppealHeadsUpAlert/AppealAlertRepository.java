package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
import java.util.List;
public interface AppealAlertRepository {
 boolean put(AppealAlert alert); AppealAlert get(String id); List<AppealAlert> all(); AppealAlertStatus getStatus(String id); boolean setStatus(String id,AppealAlertStatus status); void remove(String id); void clear(); int size();
}
