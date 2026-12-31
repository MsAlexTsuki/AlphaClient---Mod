package com.alpharip.staffmod.Prototypes.BlockAttacks;

import java.util.List;

/** Complete in-process policy pipeline: validation, priority evaluation, bounded audit history, and snapshots. */
public final class AttackRestrictionService {
    private final AttackRestrictionRegistry registry = new AttackRestrictionRegistry();
    private final AttackRestrictionSettings settings = new AttackRestrictionSettings();
    private final AttackRestrictionHistory history = new AttackRestrictionHistory();
    private final AttackRestrictionEvaluator evaluator = new AttackRestrictionEvaluator();
    private long sequence;

    public AttackRestrictionRegistry registry() {
        return registry;
    }

    public AttackRestrictionSettings settings() {
        return settings;
    }

    public synchronized AttackRestrictionResult evaluate(AttackContext context) {
        AttackRestrictionResult raw = evaluator.evaluate(context, settings, registry.ordered());
        boolean shouldRecord = raw.isBlocked()
                ? settings.isRecordBlocked()
                : settings.isRecordAllowed();

        AttackRestrictionRecord record = null;
        if (shouldRecord && context != null && context.isValid()) {
            if (sequence == Long.MAX_VALUE) {
                return new AttackRestrictionResult(
                        raw.decision,
                        raw.reason,
                        raw.ruleId,
                        raw.message + " Audit sequence exhausted; record not stored.",
                        null);
            }

            record = new AttackRestrictionRecord(
                    ++sequence,
                    context,
                    raw.decision,
                    raw.ruleId,
                    raw.message);
            history.add(record, settings.getMaxRecords());
        }

        return new AttackRestrictionResult(
                raw.decision,
                raw.reason,
                raw.ruleId,
                raw.message,
                record);
    }

    public synchronized List<AttackRestrictionRecord> history() {
        return history.list();
    }

    public synchronized void clearHistory() {
        history.clear();
        sequence = 0L;
    }

    public synchronized AttackRestrictionSnapshot snapshot() {
        return new AttackRestrictionSnapshot(
                settings.isEnabled(),
                settings.isDefaultAllow(),
                registry.ordered(),
                history.list(),
                sequence);
    }
}
