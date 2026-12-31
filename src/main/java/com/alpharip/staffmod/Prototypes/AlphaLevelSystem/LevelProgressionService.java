package com.alpharip.staffmod.alphalevelsystem;

/** Calculates level state from the account's total XP and a supplied progression curve. */
public final class LevelProgressionService {
    private final XpLedger ledger;
    private final LevelCurve curve;

    public LevelProgressionService(XpLedger ledger, LevelCurve curve) {
        if (ledger == null || curve == null) throw new IllegalArgumentException("ledger and curve are required");
        this.ledger = ledger;
        this.curve = curve;
    }

    public LevelSnapshot getSnapshot(String accountId) {
        long remaining = ledger.getTotalXp(accountId);
        long total = remaining;
        int level = 1;
        for (int guard = 0; guard < 100000; guard++) {
            long required = curve.getXpRequiredForNextLevel(level);
            if (required <= 0L) return new LevelSnapshot(accountId, level, remaining, 0L, total, true);
            if (remaining < required) return new LevelSnapshot(accountId, level, remaining, required, total, false);
            remaining -= required;
            if (level == Integer.MAX_VALUE) return new LevelSnapshot(accountId, level, remaining, 0L, total, true);
            level++;
        }
        return new LevelSnapshot(accountId, level, remaining, 0L, total, true);
    }
}
