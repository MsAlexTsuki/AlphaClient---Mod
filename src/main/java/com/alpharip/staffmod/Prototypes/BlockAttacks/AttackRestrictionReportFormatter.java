package com.alpharip.staffmod.Prototypes.BlockAttacks;
public final class AttackRestrictionReportFormatter {
    public String format(AttackRestrictionService s) {
        StringBuilder b=new StringBuilder("CoreGuard Attack Restriction Report\n");
        b.append("Enabled: ").append(s.settings().isEnabled()).append('\n');
        b.append("Rules: ").append(s.registry().ordered().size()).append('\n');
        AttackRestrictionStatistics st=new AttackRestrictionStatistics(s.history());
        b.append("Allowed: ").append(st.allowed).append('\n').append("Blocked: ").append(st.blocked).append('\n');
        for(AttackRestrictionRecord r:s.history())b.append('#').append(r.sequence).append(' ').append(r.decision).append(' ').append(r.type).append(" attacker=").append(r.attackerId).append(" target=").append(r.targetId).append(" rule=").append(r.ruleId).append(" reason=").append(r.reason).append('\n');
        return b.toString();
    }
}
