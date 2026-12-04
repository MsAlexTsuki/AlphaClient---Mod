package com.alpharip.staffmod.alphalevelsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Applies gameplay metric events to configured challenges and awards XP once per completed instance. */
public final class ChallengeService {
    private final List<ChallengeDefinition> definitions;
    private final ChallengeProgressStore progressStore;
    private final XpLedger ledger;

    public ChallengeService(List<ChallengeDefinition> definitions, ChallengeProgressStore progressStore, XpLedger ledger) {
        if (definitions == null || progressStore == null || ledger == null)
            throw new IllegalArgumentException("definitions, progressStore and ledger are required");
        this.definitions = Collections.unmodifiableList(new ArrayList<ChallengeDefinition>(definitions));
        this.progressStore = progressStore;
        this.ledger = ledger;
    }

    public List<ChallengeProgress> getChallenges(String accountId, String periodKey) {
        List<ChallengeProgress> result = new ArrayList<ChallengeProgress>();
        for (ChallengeDefinition definition : definitions) {
            String key = periodKeyFor(definition, periodKey);
            result.add(new ChallengeProgress(definition,
                    progressStore.getProgress(accountId, definition.getId(), key)));
        }
        return Collections.unmodifiableList(result);
    }

    public int recordMetric(String accountId, String metricKey, long amount, String periodKey, long timestampMillis) {
        if (accountId == null || metricKey == null || periodKey == null || amount <= 0L) return 0;
        int completed = 0;
        for (ChallengeDefinition definition : definitions) {
            if (!definition.getMetricKey().equals(metricKey)) continue;
            String scopedPeriod = periodKeyFor(definition, periodKey);
            long current = progressStore.getProgress(accountId, definition.getId(), scopedPeriod);
            if (current >= definition.getTarget()) continue;
            long next = current > Long.MAX_VALUE - amount ? Long.MAX_VALUE : current + amount;
            next = Math.min(next, definition.getTarget());
            progressStore.setProgress(accountId, definition.getId(), scopedPeriod, next);
            if (next >= definition.getTarget()) {
                String awardId = "challenge:" + definition.getId() + ":" + scopedPeriod;
                if (ledger.addAward(new XpAward(accountId, awardId, XpSource.CHALLENGE,
                        definition.getXpReward(), definition.getTitle(), timestampMillis))) completed++;
            }
        }
        return completed;
    }

    private static String periodKeyFor(ChallengeDefinition definition, String periodKey) {
        return definition.getCadence() == ChallengeCadence.ONE_TIME ? "once"
                : definition.getCadence() == ChallengeCadence.REPEATABLE ? "repeatable:" + periodKey : periodKey;
    }
}
