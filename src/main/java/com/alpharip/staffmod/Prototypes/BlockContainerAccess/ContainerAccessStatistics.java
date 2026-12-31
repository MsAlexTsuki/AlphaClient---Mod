package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Aggregates allowed/denied outcomes and counts actions in supplied audit history. */
public final class ContainerAccessStatistics {
    private final int allowed;
    private final int denied;
    private final Map<String, Integer> actions;

    public ContainerAccessStatistics(List<ContainerAccessAuditEntry> entries) {
        int allowedCount = 0;
        int deniedCount = 0;
        Map<String, Integer> actionCounts = new LinkedHashMap<String, Integer>();

        if (entries != null) {
            for (ContainerAccessAuditEntry entry : entries) {
                if (entry == null || entry.getAction() == null) {
                    continue;
                }
                if (entry.getDecision() == ContainerAccessDecision.ALLOW) {
                    allowedCount++;
                } else if (entry.getDecision() == ContainerAccessDecision.DENY) {
                    deniedCount++;
                }

                String key = entry.getAction().name();
                Integer count = actionCounts.get(key);
                actionCounts.put(key, Integer.valueOf(
                        count == null ? 1 : count.intValue() + 1));
            }
        }

        allowed = allowedCount;
        denied = deniedCount;
        actions = Collections.unmodifiableMap(actionCounts);
    }

    public int getAllowed() {
        return allowed;
    }

    public int getDenied() {
        return denied;
    }

    public Map<String, Integer> getActions() {
        return actions;
    }
}
