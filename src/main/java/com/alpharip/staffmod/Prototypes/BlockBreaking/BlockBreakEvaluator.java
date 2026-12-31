package com.alpharip.staffmod.Prototypes.BlockBreaking;

import java.util.List;

/** Applies the protected-region guard and ordered first-match rule policy. */
public final class BlockBreakEvaluator {
    public BlockBreakResult evaluate(
            BlockBreakContext context,
            BlockBreakSettings settings,
            List<BlockBreakRule> rules) {
        if (context == null || !hasText(context.playerId) || !hasText(context.blockId)
                || !hasText(context.worldId) || context.timestamp < 0L) {
            return result(BlockBreakDecision.BLOCK, BlockBreakReason.INVALID_CONTEXT,
                    "", "Missing or invalid block-break context.");
        }
        if (settings == null) {
            return result(BlockBreakDecision.BLOCK, BlockBreakReason.INVALID_CONTEXT,
                    "", "Block-break settings are unavailable.");
        }
        if (!settings.isEnabled()) {
            return result(BlockBreakDecision.ALLOW, BlockBreakReason.DISABLED,
                    "", "Restrictions are disabled.");
        }
        if (context.protectedRegion) {
            return result(BlockBreakDecision.BLOCK, BlockBreakReason.PROTECTED_REGION,
                    "", "The supplied context marks this region as protected.");
        }
        if (rules != null) {
            for (BlockBreakRule rule : rules) {
                if (rule == null || !rule.isEnabled() || !rule.matches(context)) {
                    continue;
                }
                if (rule.getDecision() == null) {
                    return result(BlockBreakDecision.BLOCK, BlockBreakReason.INVALID_CONTEXT,
                            rule.getId(), "Matched rule has no decision.");
                }
                return result(rule.getDecision(), BlockBreakReason.RULE_MATCH,
                        rule.getId(), safeReason(rule.getReason()));
            }
        }
        return result(
                settings.isDefaultAllow() ? BlockBreakDecision.ALLOW : BlockBreakDecision.BLOCK,
                BlockBreakReason.NO_MATCH,
                "",
                "No rule matched; the configured default decision was applied.");
    }

    private static BlockBreakResult result(
            BlockBreakDecision decision, BlockBreakReason reason, String id, String message) {
        return new BlockBreakResult(decision, reason, id, message, null);
    }

    private static boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private static String safeReason(String value) {
        return hasText(value) ? value.trim() : "Matched block-break rule.";
    }
}
