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
        return evaluate(context, null);
    }

    public synchronized AttackRestrictionResult evaluate(
            AttackContext context,
            AttackPermission permissions) {
        AttackRestrictionResult raw;

        if (context != null
                && context.isValid()
                && permissions != null
                && permissions.mayBypassRestrictions(context.attackerId)) {
            raw = new AttackRestrictionResult(
                    AttackDecision.ALLOW,
                    AttackBlockReason.PERMISSION_BYPASS,
                    "",
                    "Attack restriction bypass permission granted.",
                    null);
        } else {
            raw = evaluator.evaluate(context, settings, registry.ordered());
        }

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
                    sequence + 1L,
                    context,
                    raw.decision,
                    raw.ruleId,
                    raw.message);
            history.add(record, settings.getMaxRecords());
            sequence++;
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

    public synchronized AttackRuleValidation replaceRules(List<AttackRestrictionRule> rules) {
        return registry.replaceAll(rules);
    }

    public synchronized boolean restore(AttackRestrictionSnapshot snapshot) {
        if (snapshot == null || snapshot.sequence < 0L) {
            return false;
        }

        for (AttackRestrictionRecord record : snapshot.records) {
            if (record == null || record.sequence < 1L || record.sequence > snapshot.sequence) {
                return false;
            }
        }

        AttackRuleValidation validation = registry.replaceAll(snapshot.rules);
        if (!validation.isValid()) {
            return false;
        }

        settings.setEnabled(snapshot.enabled);
        settings.setDefaultAllow(snapshot.defaultAllow);
        history.clear();
        for (AttackRestrictionRecord record : snapshot.records) {
            history.add(record, settings.getMaxRecords());
        }
        sequence = snapshot.sequence;
        return true;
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
