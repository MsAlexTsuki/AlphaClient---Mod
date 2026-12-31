package com.alpharip.staffmod.Prototypes.BlockBreaking;

import java.util.List;

/**
 * Coordinates evaluation and bounded history. The caller supplies normalized
 * contexts; this service does not register Minecraft events itself.
 */
public final class BlockBreakService {
    private final BlockBreakSettings settings;
    private final BlockBreakRuleRegistry registry;
    private final BlockBreakHistory history;
    private final BlockBreakEvaluator evaluator;
    private final BlockBreakRateLimiter rateLimiter;
    private long sequence;

    public BlockBreakService() {
        this(
                new BlockBreakSettings(),
                new BlockBreakRuleRegistry(),
                new BlockBreakHistory(),
                new BlockBreakEvaluator(),
                new BlockBreakRateLimiter());
    }

    public BlockBreakService(
            BlockBreakSettings settings,
            BlockBreakRuleRegistry registry,
            BlockBreakHistory history,
            BlockBreakEvaluator evaluator) {
        this(settings, registry, history, evaluator, new BlockBreakRateLimiter());
    }

    public BlockBreakService(
            BlockBreakSettings settings,
            BlockBreakRuleRegistry registry,
            BlockBreakHistory history,
            BlockBreakEvaluator evaluator,
            BlockBreakRateLimiter rateLimiter) {
        if (settings == null || registry == null || history == null
                || evaluator == null || rateLimiter == null) {
            throw new IllegalArgumentException("Block-break service dependencies are required.");
        }

        this.settings = settings;
        this.registry = registry;
        this.history = history;
        this.evaluator = evaluator;
        this.rateLimiter = rateLimiter;

        List<BlockBreakRecord> existing = history.list();
        if (!existing.isEmpty()) {
            sequence = existing.get(existing.size() - 1).sequence;
        }
    }

    public BlockBreakSettings settings() {
        return settings;
    }

    public BlockBreakRuleRegistry registry() {
        return registry;
    }

    public synchronized BlockBreakResult evaluate(BlockBreakContext context) {
        return evaluate(context, null);
    }

    public synchronized BlockBreakResult evaluate(
            BlockBreakContext context,
            BlockBreakPermission permission) {
        BlockBreakResult raw;

        if (context == null
                || context.timestamp < 0L
                || context.playerId.isEmpty()
                || context.worldId.isEmpty()
                || context.blockId.isEmpty()) {
            raw = evaluator.evaluate(context, settings, registry.ordered());
        } else if (settings.isEnabled()
                && permission != null
                && permission.mayBypass(context.playerId)) {
            raw = new BlockBreakResult(
                    BlockBreakDecision.ALLOW,
                    BlockBreakReason.PERMISSION_BYPASS,
                    "",
                    "Block-break restriction bypass permission granted.",
                    null);
        } else if (settings.isEnabled()
                && !rateLimiter.allow(
                        context.playerId,
                        context.timestamp,
                        settings.getCooldownMillis())) {
            raw = new BlockBreakResult(
                    BlockBreakDecision.BLOCK,
                    BlockBreakReason.COOLDOWN,
                    "",
                    "Repeated block-break attempt was rate limited.",
                    null);
        } else {
            raw = evaluator.evaluate(context, settings, registry.ordered());
        }

        boolean shouldRecord = raw.isBlocked()
                ? settings.recordBlocked()
                : settings.recordAllowed();
        BlockBreakRecord record = null;

        if (shouldRecord && context != null) {
            if (sequence == Long.MAX_VALUE) {
                return new BlockBreakResult(
                        raw.decision,
                        raw.reason,
                        raw.ruleId,
                        raw.message + " History sequence exhausted; record not stored.",
                        null);
            }

            record = new BlockBreakRecord(
                    ++sequence,
                    context,
                    raw.decision,
                    raw.ruleId,
                    raw.message);
            history.add(record, settings.getHistoryLimit());
        }

        return new BlockBreakResult(
                raw.decision,
                raw.reason,
                raw.ruleId,
                raw.message,
                record);
    }

    public synchronized boolean restore(BlockBreakSnapshot snapshot) {
        if (snapshot == null) {
            return false;
        }

        long highestSequence = 0L;
        for (BlockBreakRecord record : snapshot.records) {
            if (record == null || record.sequence < 1L) {
                return false;
            }
            highestSequence = Math.max(highestSequence, record.sequence);
        }

        BlockBreakRuleValidation validation = registry.replaceAll(snapshot.rules);
        if (!validation.isValid()) {
            return false;
        }

        settings.setEnabled(snapshot.enabled);
        settings.setDefaultAllow(snapshot.defaultAllow);
        history.clear();
        for (BlockBreakRecord record : snapshot.records) {
            history.add(record, settings.getHistoryLimit());
        }
        sequence = highestSequence;
        rateLimiter.clear();
        return true;
    }

    public synchronized List<BlockBreakRecord> history() {
        return history.list();
    }

    public synchronized void clearHistory() {
        history.clear();
        sequence = 0L;
        rateLimiter.clear();
    }
}
