package com.alpharip.staffmod.Prototypes.BlockBreaking;

/** Formats block-break policy state and the retained decision history. */
public final class BlockBreakReportFormatter {
    public String format(BlockBreakService service) {
        if (service == null) {
            return "CoreGuard Block-Break Restriction Report\nService: unavailable";
        }

        BlockBreakStatistics statistics = new BlockBreakStatistics(service.history());
        StringBuilder report =
                new StringBuilder("CoreGuard Block-Break Restriction Report\n");
        report.append("Enabled: ").append(service.settings().isEnabled()).append('\n');
        report.append("Rules: ").append(service.registry().size()).append('\n');
        report.append("Allowed: ").append(statistics.allowed).append('\n');
        report.append("Blocked: ").append(statistics.blocked).append('\n');

        for (BlockBreakRecord record : service.history()) {
            report.append('#').append(record.sequence)
                    .append(' ').append(record.decision)
                    .append(" player=").append(record.playerId)
                    .append(" block=").append(record.blockId)
                    .append(" at ").append(record.x).append(',')
                    .append(record.y).append(',').append(record.z)
                    .append(" rule=").append(record.ruleId)
                    .append(" reason=").append(record.message)
                    .append('\n');
        }
        return report.toString();
    }
}
