package com.alpharip.staffmod.chattriage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
public final class InMemoryTriageMessageRepository implements TriageMessageRepository {
    private final Map<TriageLane,List<TriageMessage>> messages=new EnumMap<TriageLane,List<TriageMessage>>(TriageLane.class);
    public InMemoryTriageMessageRepository() {
        for(TriageLane lane:TriageLane.values())messages.put(lane,new ArrayList<TriageMessage>());
    }
    @Override public synchronized void add(TriageMessage message,int capacity) {
        if(message==null||capacity<1)return;
        List<TriageMessage> lane=messages.get(message.getLane());
        lane.add(message);
        while(lane.size()>capacity)lane.remove(0);
    }
    @Override public synchronized List<TriageMessage> get(TriageLane lane) {
        List<TriageMessage> values=messages.get(lane==null?TriageLane.OTHER:lane);
        return Collections.unmodifiableList(new ArrayList<TriageMessage>(values));
    }
    @Override public synchronized List<TriageMessage> all() {
        List<TriageMessage> result=new ArrayList<TriageMessage>();
        for(TriageLane lane:TriageLane.values())result.addAll(messages.get(lane));
        return Collections.unmodifiableList(result);
    }
    @Override public synchronized void clear() {
        for(List<TriageMessage> lane:messages.values())lane.clear();
    }
}
