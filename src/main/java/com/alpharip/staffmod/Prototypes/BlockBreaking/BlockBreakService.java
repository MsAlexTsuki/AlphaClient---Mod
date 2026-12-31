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
    private long sequence;

    public BlockBreakService() {
        this(new BlockBreakSettings(), new BlockBreakRuleRegistry(),
                new BlockBreakHistory(), new BlockBreakEvaluator());
    }

    public BlockBreakService(
            BlockBreakSettings settings,
            BlockBreakRuleRegistry registry,
            BlockBreakHistory history,
            BlockBreakEvaluator evaluator) {
        if (settings == null || registry == null || history == null || evaluator == null) {
            throw new IllegalArgumentException("Block-break service dependencies are required.");
        }
        this.settings = settings;
        this.registry = registry;
        this.history = history;
        this.evaluator = evaluator;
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
        BlockBreakResult raw = evaluator.evaluate(context, settings, registry.ordered());
        boolean shouldRecord = raw.isBlocked()
                ? settings.recordBlocked()
                : settings.recordAllowed();

        BlockBreakRecord record = null;
        if (shouldRecord && context != null) {
            if (sequence == Long.MAX_VALUE) {
                return new BlockBreakResult(
                        raw.decision, raw.reason, raw.ruleId,
                        raw.message + " History sequence exhausted; record not stored.", null);
            }
            record = new BlockBreakRecord(
                    ++sequence, context, raw.decision, raw.ruleId, raw.message);
            history.add(record, settings.getHistoryLimit());
        }

        return new BlockBreakResult(
                raw.decision, raw.reason, raw.ruleId, raw.message, record);
    }

    public synchronized List<BlockBreakRecord> history() {
        return history.list();
    }

    public synchronized void clearHistory() {
        history.clear();
        sequence = 0L;
    }
}
