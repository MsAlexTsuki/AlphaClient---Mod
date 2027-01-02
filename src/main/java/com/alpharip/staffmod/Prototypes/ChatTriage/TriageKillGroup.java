package com.alpharip.staffmod.chattriage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class TriageKillGroup {
    private final String player;
    private final List<TriageKillEvent> events;
    public TriageKillGroup(String player,List<TriageKillEvent> events) {
        this.player=player;
        this.events=Collections.unmodifiableList(new ArrayList<TriageKillEvent>(events));
    }
    public String getPlayer() {
        return player;
    }
    public List<TriageKillEvent> getEvents() {
        return events;
    }
    public int getKillCount() {
        return events.size();
    }
    public long getLastTimestamp() {
        return events.isEmpty()?0L:events.get(events.size()-1).getTimestamp();
    }
}
