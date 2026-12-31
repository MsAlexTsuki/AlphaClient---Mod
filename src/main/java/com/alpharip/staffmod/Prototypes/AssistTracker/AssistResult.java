package com.alpharip.staffmod.prototypes.assisttracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AssistResult {
    private final String victimId;
    private final String victimName;
    private final String killerId;
    private final List<AssistRecord> assists;

    public AssistResult(String victimId, String victimName, String killerId, List<AssistRecord> assists) {
        this.victimId = victimId;
        this.victimName = victimName;
        this.killerId = killerId;
        this.assists = Collections.unmodifiableList(new ArrayList<AssistRecord>(assists));
    }

    public String getVictimId() { return victimId; }
    public String getVictimName() { return victimName; }
    public String getKillerId() { return killerId; }
    public List<AssistRecord> getAssists() { return assists; }
    public int getAssistCount() { return assists.size(); }
}
