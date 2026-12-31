package com.alpharip.staffmod.Prototypes.BlockBreaking;
public final class BlockBreakReportFormatter {
    public String format(BlockBreakService s) {
        BlockBreakStatistics st=new BlockBreakStatistics(s.history());
        StringBuilder b=new StringBuilder("CoreGuard Block-Break Restriction Report\n");
        b.append("Enabled: ").append(s.settings().isEnabled()).append("\nRules: ").append(s.registry().size()).append("\nAllowed: ").append(st.allowed).append("\nBlocked: ").append(st.blocked).append('\n');
        for(BlockBreakRecord r:s.history())b.append('#').append(r.sequence).append(' ').append(r.decision).append(" player=").append(r.playerId).append(" block=").append(r.blockId).append(" at ").append(r.x).append(',').append(r.y).append(',').append(r.z).append(" rule=").append(r.ruleId).append(" reason=").append(r.message).append('\n');
        return b.toString();
    }
}
