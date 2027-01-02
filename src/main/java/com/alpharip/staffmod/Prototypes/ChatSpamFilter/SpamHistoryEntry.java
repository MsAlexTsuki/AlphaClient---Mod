package com.alpharip.staffmod.chatspamfilter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SpamHistoryEntry {
    private final long id;
    private final String playerId;
    private final String message;
    private final long timestamp;
    private final int score;
    private final List<SpamFinding> findings;

    public SpamHistoryEntry(long id, String playerId, String message, long timestamp, int score, List<SpamFinding> findings) {
        if (id < 0L || timestamp < 0L) throw new IllegalArgumentException("id and timestamp must not be negative");
        this.id = id;
        this.playerId = playerId;
        this.message = message;
        this.timestamp = timestamp;
        this.score = score;
        this.findings = Collections.unmodifiableList(new ArrayList<SpamFinding>(findings));
    }

    public long getId() { return id; }
    public String getPlayerId() { return playerId; }
    public String getMessage() { return message; }
    public long getTimestamp() { return timestamp; }
    public int getScore() { return score; }
    public List<SpamFinding> getFindings() { return findings; }
}