package com.alpharip.staffmod.chatspamfilter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SpamDecision {
    private final SpamResultCode code;
    private final String playerId;
    private final int score;
    private final List<SpamFinding> findings;
    private final String message;

    public SpamDecision(SpamResultCode code, String playerId, int score, List<SpamFinding> findings, String message) {
        if (code == null) throw new IllegalArgumentException("code is required");
        this.code = code;
        this.playerId = playerId == null ? "" : playerId;
        this.score = score;
        this.findings = Collections.unmodifiableList(new ArrayList<SpamFinding>(findings));
        this.message = message == null ? "" : message;
    }

    public SpamResultCode getCode() { return code; }
    public String getPlayerId() { return playerId; }
    public int getScore() { return score; }
    public List<SpamFinding> getFindings() { return findings; }
    public String getMessage() { return message; }
    public boolean isSpam() { return code == SpamResultCode.SPAM_DETECTED; }
}