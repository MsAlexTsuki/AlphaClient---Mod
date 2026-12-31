package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable filter for container-access audit history. */
public final class ContainerAccessHistoryQuery {
    private final String actor;
    private final String container;
    private final ContainerAccessAction action;
    private final ContainerAccessDecision decision;
    private final long from;
    private final long to;

    public ContainerAccessHistoryQuery(
            String actor,
            String container,
            ContainerAccessAction action,
            ContainerAccessDecision decision,
            long from,
            long to) {
        if (from > 0L && to > 0L && to < from) {
            throw new IllegalArgumentException("End timestamp cannot precede start timestamp.");
        }
        this.actor = clean(actor);
        this.container = clean(container);
        this.action = action;
        this.decision = decision;
        this.from = from;
        this.to = to;
    }

    public List<ContainerAccessAuditEntry> apply(List<ContainerAccessAuditEntry> entries) {
        List<ContainerAccessAuditEntry> result = new ArrayList<ContainerAccessAuditEntry>();
        if (entries == null) {
            return Collections.unmodifiableList(result);
        }

        for (ContainerAccessAuditEntry entry : entries) {
            if (entry == null) {
                continue;
            }
            if (!actor.isEmpty() && !actor.equals(entry.getActor())) {
                continue;
            }
            if (!container.isEmpty() && !container.equals(entry.getContainer())) {
                continue;
            }
            if (action != null && action != entry.getAction()) {
                continue;
            }
            if (decision != null && decision != entry.getDecision()) {
                continue;
            }
            if (from > 0L && entry.getTimestamp() < from) {
                continue;
            }
            if (to > 0L && entry.getTimestamp() > to) {
                continue;
            }
            result.add(entry);
        }
        return Collections.unmodifiableList(result);
    }

    private static String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
