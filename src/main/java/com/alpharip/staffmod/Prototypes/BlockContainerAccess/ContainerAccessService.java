package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.List;

/** Coordinates access decisions, bypass permissions, audit history and snapshot restore. */
public final class ContainerAccessService {
    private final ContainerAccessRuleRegistry rules;
    private final ContainerAccessPermission permission;
    private final ContainerAccessAuditLog audit;
    private final ContainerAccessEvaluator evaluator;
    private ContainerAccessPolicy policy;
    private long sequence = 1L;

    public ContainerAccessService(ContainerAccessPolicy policy, ContainerAccessRuleRegistry rules,
            ContainerAccessPermission permission, ContainerAccessAuditLog audit) {
        this.policy = policy == null ? ContainerAccessPolicy.defaults() : policy;
        this.rules = rules == null ? new ContainerAccessRuleRegistry() : rules;
        this.permission = permission == null
                ? new DenyByDefaultContainerAccessPermission() : permission;
        this.audit = audit == null ? new InMemoryContainerAccessAuditLog() : audit;
        this.evaluator = new ContainerAccessEvaluator();
    }

    public synchronized ContainerAccessResult evaluate(ContainerAccessContext context) {
        ContainerAccessEvaluation evaluation;
        if (context != null && context.isValid()
                && permission.canBypass(context.getSubject().getId(), context)) {
            evaluation = new ContainerAccessEvaluation(ContainerAccessDecision.ALLOW,
                    ContainerAccessReason.BYPASS, "", "Explicit bypass permission.");
        } else {
            evaluation = evaluator.evaluate(context, policy, rules.ordered());
        }

        ContainerAccessAuditEntry entry = null;
        if (context != null && context.isValid() && policy.isAuditEnabled()) {
            if (sequence == Long.MAX_VALUE) {
                throw new IllegalStateException("Container-access audit sequence exhausted.");
            }
            entry = new ContainerAccessAuditEntry(sequence++, context, evaluation);
            audit.append(entry, policy.getHistoryLimit());
        }
        return new ContainerAccessResult(evaluation, entry);
    }

    public synchronized void setPolicy(ContainerAccessPolicy replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Policy is required.");
        }
        policy = replacement;
    }

    public synchronized ContainerAccessPolicy getPolicy() {
        return policy;
    }

    public ContainerAccessRuleRegistry getRules() {
        return rules;
    }

    public List<ContainerAccessAuditEntry> getAudit() {
        return audit.snapshot();
    }

    public synchronized ContainerAccessSnapshot snapshot() {
        return new ContainerAccessSnapshot(policy, rules.ordered(), audit.snapshot(), sequence);
    }

    public synchronized void restore(ContainerAccessSnapshot snapshot) {
        if (snapshot == null || snapshot.getPolicy() == null || snapshot.getNext() < 1L
                || snapshot.getRules() == null || snapshot.getAudit() == null) {
            throw new IllegalArgumentException("Snapshot is missing required state.");
        }

        ContainerAccessRuleRegistry candidate = new ContainerAccessRuleRegistry();
        ContainerAccessRuleValidation validation = candidate.replaceAll(snapshot.getRules());
        if (!validation.isValid()) {
            throw new IllegalArgumentException("Snapshot contains invalid rules: " + validation.errors);
        }
        for (ContainerAccessAuditEntry entry : snapshot.getAudit()) {
            if (entry == null) {
                throw new IllegalArgumentException("Snapshot audit history contains a null entry.");
            }
        }

        ContainerAccessRuleValidation applied = rules.replaceAll(candidate.ordered());
        if (!applied.isValid()) {
            throw new IllegalStateException("Validated rules could not be applied: " + applied.errors);
        }
        audit.clear();
        for (ContainerAccessAuditEntry entry : snapshot.getAudit()) {
            audit.append(entry, snapshot.getPolicy().getHistoryLimit());
        }
        policy = snapshot.getPolicy();
        sequence = snapshot.getNext();
    }

    public ContainerAccessStatistics statistics() {
        return new ContainerAccessStatistics(audit.snapshot());
    }
}
