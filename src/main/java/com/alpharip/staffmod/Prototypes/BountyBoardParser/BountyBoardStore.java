package com.alpharip.staffmod.prototypes.bountyboard;
import java.util.*;
/** Current bounty repository and bounded local change history. */
public final class BountyBoardStore {
 public static final class HistoryEvent {
  private final String type,player,before,after,source;private final long timestamp;
  public HistoryEvent(String t,String p,String b,String a,String s,long time){type=t;player=p==null?"":p;before=b==null?"":b;after=a==null?"":a;source=s==null?"":s;timestamp=time;}
  public String getType(){return type;}public String getPlayer(){return player;}public String getBefore(){return before;}public String getAfter(){return after;}public String getSource(){return source;}public long getTimestamp(){return timestamp;}
 }
 private final Map<String,BountyEntry> entries=new LinkedHashMap<String,BountyEntry>();private final List<HistoryEvent> history=new ArrayList<HistoryEvent>();private final int historyLimit;
 public BountyBoardStore(int limit){if(limit<1)throw new IllegalArgumentException("History limit must be positive.");historyLimit=limit;}
 public synchronized BountyEntry get(String key){return entries.get(key);}public synchronized void put(BountyEntry e){if(e==null)throw new IllegalArgumentException("Entry required.");entries.put(e.getKey(),e);}
 public synchronized boolean remove(String key){return entries.remove(key)!=null;}public synchronized void clear(){entries.clear();}
 public synchronized List<BountyEntry> snapshot(){return Collections.unmodifiableList(new ArrayList<BountyEntry>(entries.values()));}
 public synchronized void record(HistoryEvent e){history.add(e);while(history.size()>historyLimit)history.remove(0);}
 public synchronized List<HistoryEvent> history(int limit){List<HistoryEvent> out=new ArrayList<HistoryEvent>();for(int i=history.size()-1;i>=0&&out.size()<Math.max(0,limit);i--)out.add(history.get(i));return Collections.unmodifiableList(out);}
}