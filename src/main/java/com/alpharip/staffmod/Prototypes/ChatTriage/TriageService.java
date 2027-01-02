package com.alpharip.staffmod.chattriage;
import java.util.ArrayList;import java.util.Collections;import java.util.Comparator;import java.util.List;
public final class TriageService {
    private TriageSettings settings;private final TriageRuleRepository rules;private final TriageLaneRepository lanes;
    private final TriageMessageRepository messages;private final TriageRuleMatcher matcher;
    private final TriageUnreadTracker unread=new TriageUnreadTracker();private final TriageClock clock;
    private TriageKillAggregator kills;
    public TriageService(TriageSettings settings,TriageRuleRepository rules,TriageLaneRepository lanes,
            TriageMessageRepository messages,TriageClock clock){
        if(settings==null||rules==null||lanes==null||messages==null||clock==null)throw new IllegalArgumentException("Dependencies required");
        this.settings=settings;this.rules=rules;this.lanes=lanes;this.messages=messages;this.clock=clock;
        this.matcher=new TriageRuleMatcher();this.kills=new TriageKillAggregator(settings.getKillWindowMillis(),settings.getMaxKillEntries());
    }
    public static TriageService createDefault(){TriageSettings s=TriageSettings.defaults();return new TriageService(s,new InMemoryTriageRuleRepository(),new InMemoryTriageLaneRepository(),new InMemoryTriageMessageRepository(),new SystemTriageClock());}
    public synchronized TriageSettings getSettings(){return settings;}
    public synchronized void setSettings(TriageSettings value){if(value==null)throw new IllegalArgumentException("settings");settings=value;kills=new TriageKillAggregator(value.getKillWindowMillis(),value.getMaxKillEntries());}
    public synchronized boolean addRule(TriageRule rule){return rules.add(rule);}
    public synchronized boolean removeRule(String id){return rules.remove(id);}
    public synchronized boolean updateLane(TriageLaneDefinition definition){return lanes.update(definition);}
    public synchronized TriageRouteResult route(String id,String text,String sender,String source,long timestamp,boolean activeLane){
        if(!settings.isEnabled())return result(TriageResultCode.DISABLED,null,Collections.<TriageLane>emptyList(),"Triage is disabled");
        if(id==null||id.trim().isEmpty()||text==null||text.length()>settings.getMaxMessageLength()||timestamp<0L)
            return result(TriageResultCode.INVALID_MESSAGE,null,Collections.<TriageLane>emptyList(),"Message data is invalid or exceeds configured length");
        for(TriageMessage existing:messages.all())if(existing.getId().equals(id))\n            return result(TriageResultCode.DUPLICATE_ID,null,Collections.<TriageLane>emptyList(),"Message ID already exists");\n        List<TriageRule> ordered=new ArrayList<TriageRule>(rules.snapshot());
        Collections.sort(ordered,new Comparator<TriageRule>(){@Override public int compare(TriageRule a,TriageRule b){return Integer.compare(b.getPriority(),a.getPriority());}});
        List<TriageLane> destinations=new ArrayList<TriageLane>();
        for(TriageRule rule:ordered)if(rule.isEnabled()&&matcher.match(rule,text)!=null){
            if(lanes.get(rule.getLane())!=null&&lanes.get(rule.getLane()).isEnabled()&&!destinations.contains(rule.getLane())){
                destinations.add(rule.getLane());if(!settings.isMultiMatch())break;
            }
        }
        if(destinations.isEmpty())destinations.add(TriageLane.OTHER);
        List<TriageLane> accepted=new ArrayList<TriageLane>();
        TriageMessage primary=null;
        for(TriageLane lane:destinations){
            TriageLaneDefinition definition=lanes.get(lane);
            if(definition==null||!definition.isEnabled())continue;
            TriageMessage message=new TriageMessage(id,text,sender,source,lane,timestamp);
            messages.add(message,definition.getCapacity());accepted.add(lane);if(primary==null)primary=message;
            unread.record(lane,activeLane&&lane==destinations.get(0));
        }
        if(accepted.isEmpty())return result(TriageResultCode.LANE_DISABLED,null,accepted,"No destination lane is enabled");
        return result(accepted.size()>1?TriageResultCode.MULTI_ROUTED:TriageResultCode.ROUTED,primary,accepted,"Message routed");
    }
    public synchronized List<TriageMessage> getMessages(TriageLane lane){return messages.get(lane);}
    public synchronized void markRead(TriageLane lane){unread.markRead(lane);}
    public synchronized int getUnread(TriageLane lane){return unread.getUnread(lane);}
    public synchronized TriageKillGroup recordKill(TriageKillEvent event){return kills.add(event);}
    public synchronized TriageSnapshot snapshot(){
        List<TriageLaneDefinition> laneList=lanes.snapshot();
        return new TriageSnapshot(settings,laneList,rules.snapshot(),messages.all(),unread.snapshot());
    }
    public synchronized TriageStatistics statistics(){
        java.util.EnumMap<TriageLane,Integer> counts=new java.util.EnumMap<TriageLane,Integer>(TriageLane.class);
        for(TriageLane lane:TriageLane.values())counts.put(lane,messages.get(lane).size());
        return new TriageStatistics(counts);
    }
    public synchronized void clear(){messages.clear();unread.clear();kills.clear();}
    private TriageRouteResult result(TriageResultCode code,TriageMessage message,List<TriageLane> lanes,String detail){return new TriageRouteResult(code,message,lanes,detail);}
}
