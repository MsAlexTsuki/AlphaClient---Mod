package com.alpharip.staffmod.prototypes.assisttracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AssistSnapshot {
    private final List<AssistRecord> recentRecords;
    private final List<AssistPlayerStats> playerStats;
    private final int trackedVictims;

    public AssistSnapshot(List<AssistRecord> recentRecords, List<AssistPlayerStats> playerStats,
                          int trackedVictims) {
        this.recentRecords = Collections.unmodifiableList(new ArrayList<AssistRecord>(recentRecords));
        this.playerStats = Collections.unmodifiableList(new ArrayList<AssistPlayerStats>(playerStats));
        this.trackedVictims = trackedVictims;
    }

    public List<AssistRecord> getRecentRecords() { return recentRecords; }
    public List<AssistPlayerStats> getPlayerStats() { return playerStats; }
    public int getTrackedVictims() { return trackedVictims; }
}
