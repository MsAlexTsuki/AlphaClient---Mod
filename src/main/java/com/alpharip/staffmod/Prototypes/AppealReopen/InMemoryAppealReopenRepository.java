package com.alpharip.staffmod.Prototypes.AppealReopen;
import java.util.*;public final class InMemoryAppealReopenRepository implements AppealReopenRepository {
 private final Map<String,AppealReopenCase> items=new LinkedHashMap<String,AppealReopenCase>();private final Map<String,List<AppealReopenEvent>> logs=new HashMap<String,List<AppealReopenEvent>>();
 public synchronized boolean create(AppealReopenCase x,AppealReopenEvent e,int max,int h){if(items.containsKey(x.getId())||items.size()>=max)return false;items.put(x.getId(),x);List<AppealReopenEvent> l=new ArrayList<AppealReopenEvent>();l.add(e);trim(l,h);logs.put(x.getId(),l);return true;}
 public synchronized AppealReopenCase find(String id){return items.get(id);}public synchronized List<AppealReopenCase> snapshot(){return Collections.unmodifiableList(new ArrayList<AppealReopenCase>(items.values()));}
 public synchronized List<AppealReopenEvent> events(String id){List<AppealReopenEvent> l=logs.get(id);return l==null?Collections.<AppealReopenEvent>emptyList():Collections.unmodifiableList(new ArrayList<AppealReopenEvent>(l));}
 public synchronized boolean update(AppealReopenCase old,AppealReopenCase next,AppealReopenEvent event,int max){AppealReopenCase cur=items.get(old.getId());if(cur==null||cur.getUpdatedAt()!=old.getUpdatedAt()||cur.getStatus()!=old.getStatus())return false;
 items.put(next.getId(),next);List<AppealReopenEvent> l=logs.get(next.getId());if(l==null){l=new ArrayList<AppealReopenEvent>();logs.put(next.getId(),l);}l.add(event);trim(l,max);return true;}
 private void trim(List<AppealReopenEvent> l,int max){while(l.size()>max)l.remove(0);}}
