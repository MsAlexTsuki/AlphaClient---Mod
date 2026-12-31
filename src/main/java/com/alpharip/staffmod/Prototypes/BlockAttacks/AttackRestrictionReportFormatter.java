package com.alpharip.staffmod.Prototypes.BlockAttacks;

/** Formats current attack-restriction settings and bounded audit history. */
public final class AttackRestrictionReportFormatter {
    public String format(AttackRestrictionService service) {
        if (service == null) {
            return "CoreGuard Attack Restriction Report\nService: unavailable";
        }

        AttackRestrictionStatistics statistics =
                new AttackRestrictionStatistics(service.history());
        StringBuilder report = new StringBuilder("CoreGuard Attack Restriction Report\n");
        report.append("Enabled: ").append(service.settings().isEnabled()).append('\n');
        report.append("Rules: ").append(service.registry().ordered().size()).append('\n');
        report.append("Allowed: ").append(statistics.allowed).append('\n');
        report.append("Blocked: ").append(statistics.blocked).append('\n');

        for (AttackRestrictionRecord record : service.history()) {
            report.append('#').append(record.sequence)
                    .append(' ').append(record.decision)
                    .append(' ').append(record.type)
                    .append(" attacker=").append(record.attackerId)
                    .append(" target=").append(record.targetId)
                    .append(" rule=").append(record.ruleId)
                    .append(" reason=").append(record.reason)
                    .append('\n');
        }
        return report.toString();
    }
}
