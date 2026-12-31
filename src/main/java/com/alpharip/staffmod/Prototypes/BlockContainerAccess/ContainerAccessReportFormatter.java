package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.List;

/** Formats container-access policy configuration and supplied audit history. */
public final class ContainerAccessReportFormatter {
    public String format(
            ContainerAccessPolicy policy,
            List<ContainerAccessRule> rules,
            List<ContainerAccessAuditEntry> audit) {
        StringBuilder report = new StringBuilder("Container Access Policy\n");
        report.append("Enabled: ").append(policy != null && policy.isEnabled()).append('\n');
        report.append("Fallback: ")
                .append(policy == null ? ContainerAccessDecision.ALLOW : policy.getFallback())
                .append('\n');
        report.append("Rules: ").append(rules == null ? 0 : rules.size()).append('\n');
        report.append("Audit records: ").append(audit == null ? 0 : audit.size()).append('\n');

        if (rules != null) {
            for (ContainerAccessRule rule : rules) {
                if (rule == null) {
                    continue;
                }
                report.append("- ").append(rule.getId())
                        .append(" [").append(rule.getPriority()).append("] ")
                        .append(rule.getDecision())
                        .append(' ').append(rule.getActions())
                        .append('\n');
            }
        }
        return report.toString();
    }
}
