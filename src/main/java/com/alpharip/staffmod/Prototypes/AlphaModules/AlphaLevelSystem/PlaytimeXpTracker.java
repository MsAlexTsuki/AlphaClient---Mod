package com.alpharip.staffmod.alphalevelsystem;

/** Converts confirmed active playtime into idempotent XP awards. Caller controls when time is counted. */
public final class PlaytimeXpTracker {
    private final XpLedger ledger;
    private final PlaytimeXpConfig config;

    public PlaytimeXpTracker(XpLedger ledger, PlaytimeXpConfig config) {
        if (ledger == null || config == null) throw new IllegalArgumentException("ledger and config are required");
        this.ledger = ledger;
        this.config = config;
    }

    public int recordActiveSeconds(String accountId, String sessionId, long elapsedSeconds, long timestampMillis) {
        if (accountId == null || sessionId == null || sessionId.trim().isEmpty() || elapsedSeconds <= 0L) return 0;
        long intervals = elapsedSeconds / config.getSecondsPerAward();
        int awarded = 0;
        for (long i = 0L; i < intervals && i < Integer.MAX_VALUE; i++) {
            String id = "playtime:" + sessionId + ":" + i;
            XpAward award = new XpAward(accountId, id, XpSource.PLAYTIME,
                    config.getXpPerAward(), "Active playtime", timestampMillis);
            if (ledger.addAward(award)) awarded++;
        }
        return awarded;
    }
}
