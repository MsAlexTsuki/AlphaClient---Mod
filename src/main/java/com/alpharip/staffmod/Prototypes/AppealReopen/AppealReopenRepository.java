package com.alpharip.staffmod.Prototypes.AppealReopen;
import java.util.*;public interface AppealReopenRepository {
 boolean create(AppealReopenCase item,AppealReopenEvent event,int max,int historyMax);AppealReopenCase find(String id);List<AppealReopenCase> snapshot();List<AppealReopenEvent> events(String id);
 boolean update(AppealReopenCase expected,AppealReopenCase next,AppealReopenEvent event,int historyMax);}
