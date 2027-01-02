package com.alpharip.staffmod.chattriage;
import java.util.EnumMap;import java.util.Map;
public final class TriageUnreadTracker {
    private final Map<TriageLane,Integer> unread=new EnumMap<TriageLane,Integer>(TriageLane.class);
    public TriageUnreadTracker(){for(TriageLane lane:TriageLane.values())unread.put(lane,0);}
    public synchronized void record(TriageLane lane,boolean active){if(!active)unread.put(lane,unread.get(lane)+1);}
    public synchronized void markRead(TriageLane lane){unread.put(lane,0);}
    public synchronized int getUnread(TriageLane lane){return unread.get(lane==null?TriageLane.OTHER:lane);}
    public synchronized Map<TriageLane,Integer> snapshot(){return new EnumMap<TriageLane,Integer>(unread);}
    public synchronized void clear(){for(TriageLane lane:TriageLane.values())unread.put(lane,0);}
}
