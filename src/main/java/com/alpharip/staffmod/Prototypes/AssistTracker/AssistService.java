package com.alpharip.staffmod.prototypes.assisttracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AssistService {
    private final AssistConfig config;
    private final AssistLedger ledger;
    private final AssistHistory history;
    private AssistSession session;

    public AssistService(AssistConfig config) {
        this.config = AssistValidator.validate(config);
        this.ledger = new AssistLedger(config.getMaximumTrackedVictims());
        this.history = new AssistHistory(config.getMaximumHistoryRecords());
        this.session = new AssistSession(System.currentTimeMillis());
    }

    public synchronized boolean recordDamage(DamageEvent event) {
        return session != null && !session.isFinished() && ledger.record(event);
    }

    public synchronized AssistResult resolveKill(String victimId, String victimName,
                                                 String killerId, long timestamp) {
        if (session == null || session.isFinished() || victimId == null || killerId == null) {
            return new AssistResult(victimId, victimName, killerId,
                    Collections.<AssistRecord>emptyList());
        }
        List<AssistRecord> awarded = new ArrayList<AssistRecord>();
        for (DamageContribution contribution : ledger.consume(victimId)) {
            long age = timestamp - contribution.getLastDamageAt();
            if (killerId.equals(contribution.getAttackerId()) || age < 0L
                    || age > config.getContributionWindowMillis()
                    || contribution.getTotalDamage() < config.getMinimumDamage()) continue;
            awarded.add(new AssistRecord(victimId, victimName, killerId,
                    contribution.getAttackerId(), contribution.getAttackerName(),
                    contribution.getTotalDamage(), contribution.getHitCount(), timestamp));
        }
        session.addAll(awarded);
        history.addAll(awarded);
        return new AssistResult(victimId, victimName, killerId, awarded);
    }

    public synchronized void startNewSession() {
        ledger.clear();
        session = new AssistSession(System.currentTimeMillis());
    }

    public synchronized void finishSession() {
        if (session != null) session.finish();
        ledger.clear();
    }

    public synchronized List<AssistRecord> getSessionRecords() {
        return session == null ? Collections.<AssistRecord>emptyList() : session.getRecords();
    }

    public synchronized List<AssistRecord> getHistory() { return history.snapshot(); }
    public synchronized List<AssistPlayerStats> getPlayerStats() {
        return AssistStats.summarize(history.snapshot());
    }
    public synchronized int getTrackedVictimCount() { return ledger.getTrackedVictimCount(); }
    public synchronized void clearHistory() { history.clear(); }
}
