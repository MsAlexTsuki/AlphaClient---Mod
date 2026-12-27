package com.alpharip.staffmod.prototypes.assisttracker;

public final class AssistRecord {
    private final String victimId;
    private final String victimName;
    private final String killerId;
    private final String assistantId;
    private final String assistantName;
    private final double contributedDamage;
    private final int hitCount;
    private final long awardedAt;

    public AssistRecord(String victimId, String victimName, String killerId,
                        String assistantId, String assistantName, double contributedDamage,
                        int hitCount, long awardedAt) {
        this.victimId = victimId;
        this.victimName = victimName;
        this.killerId = killerId;
        this.assistantId = assistantId;
        this.assistantName = assistantName;
        this.contributedDamage = contributedDamage;
        this.hitCount = hitCount;
        this.awardedAt = awardedAt;
    }

    public String getVictimId() { return victimId; }
    public String getVictimName() { return victimName; }
    public String getKillerId() { return killerId; }
    public String getAssistantId() { return assistantId; }
    public String getAssistantName() { return assistantName; }
    public double getContributedDamage() { return contributedDamage; }
    public int getHitCount() { return hitCount; }
    public long getAwardedAt() { return awardedAt; }
}
