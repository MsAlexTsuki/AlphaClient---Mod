package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable optional actor, item, decision and action audit filter. */
public final class UseHistoryQuery {
    private final String actor;
    private final String item;
    private final UseDecision decision;
    private final UseAction action;

    public UseHistoryQuery(String actor, String item, UseDecision decision, UseAction action) {
        this.actor = clean(actor);
        this.item = clean(item);
        this.decision = decision;
        this.action = action;
    }

    public List<UseAuditEntry> apply(List<UseAuditEntry> entries) {
        List<UseAuditEntry> result = new ArrayList<UseAuditEntry>();
        if (entries == null) {
            return Collections.unmodifiableList(result);
        }

        for (UseAuditEntry entry : entries) {
            if (entry == null) {
                continue;
            }
            if (!actor.isEmpty() && !actor.equals(entry.getActor())) {
                continue;
            }
            if (!item.isEmpty() && !item.equals(entry.getItem())) {
                continue;
            }
            if (decision != null && decision != entry.getDecision()) {
                continue;
            }
            if (action != null && action != entry.getAction()) {
                continue;
            }
            result.add(entry);
        }
        return Collections.unmodifiableList(result);
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
