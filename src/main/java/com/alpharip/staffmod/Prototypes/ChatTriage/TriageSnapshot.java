package com.alpharip.staffmod.chattriage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class TriageSnapshot {
    private final TriageSettings settings;
    private final List<TriageLaneDefinition> lanes;
    private final List<TriageRule> rules;
    private final List<TriageMessage> messages;
    private final Map<TriageLane,Integer> unread;
    public TriageSnapshot(TriageSettings settings,List<TriageLaneDefinition> lanes,List<TriageRule> rules,
    List<TriageMessage> messages,Map<TriageLane,Integer> unread) {
        this.settings=settings;
        this.lanes=Collections.unmodifiableList(new ArrayList<TriageLaneDefinition>(lanes));
        this.rules=Collections.unmodifiableList(new ArrayList<TriageRule>(rules));
        this.messages=Collections.unmodifiableList(new ArrayList<TriageMessage>(messages));
        this.unread=Collections.unmodifiableMap(new java.util.EnumMap<TriageLane,Integer>(unread));
    }
    public TriageSettings getSettings() {
        return settings;
    }
    public List<TriageLaneDefinition> getLanes() {
        return lanes;
    }
    public List<TriageRule> getRules() {
        return rules;
    }
    public List<TriageMessage> getMessages() {
        return messages;
    }
    public Map<TriageLane,Integer> getUnread() {
        return unread;
    }
}
