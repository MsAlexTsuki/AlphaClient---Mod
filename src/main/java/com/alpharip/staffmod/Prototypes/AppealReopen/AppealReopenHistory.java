package com.alpharip.staffmod.Prototypes.AppealReopen;
import java.util.*;public final class AppealReopenHistory {private final String id;private final List<AppealReopenEvent> events;
 public AppealReopenHistory(String id,List<AppealReopenEvent> e){this.id=id;events=Collections.unmodifiableList(new ArrayList<AppealReopenEvent>(e));}
 public String getRequestId(){return id;}public List<AppealReopenEvent> getEvents(){return events;}}
