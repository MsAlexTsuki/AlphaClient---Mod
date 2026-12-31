package com.alpharip.staffmod.prototypes.assisttracker;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AssistLedger {
    private final int maximumTrackedVictims;
    private final Map<String, Map<String, DamageContribution>> byVictim =
            new LinkedHashMap<String, Map<String, DamageContribution>>();

    public AssistLedger(int maximumTrackedVictims) {
        this.maximumTrackedVictims = maximumTrackedVictims;
    }

    public synchronized boolean record(DamageEvent event) {
        if (!AssistValidator.isValidDamageEvent(event)) return false;
        Map<String, DamageContribution> contributors = byVictim.get(event.getVictimId());
        if (contributors == null) {
            if (byVictim.size() >= maximumTrackedVictims) {
                String oldest = byVictim.keySet().iterator().next();
                byVictim.remove(oldest);
            }
            contributors = new LinkedHashMap<String, DamageContribution>();
            byVictim.put(event.getVictimId(), contributors);
        }
        DamageContribution previous = contributors.get(event.getAttackerId());
        if (previous == null) {
            contributors.put(event.getAttackerId(), new DamageContribution(event.getAttackerId(),
                    event.getAttackerName(), event.getDamage(), event.getTimestamp(),
                    event.getTimestamp(), 1));
        } else {
            contributors.put(event.getAttackerId(), previous.add(event));
        }
        return true;
    }

    public synchronized List<DamageContribution> consume(String victimId) {
        Map<String, DamageContribution> removed = byVictim.remove(victimId);
        return removed == null ? new ArrayList<DamageContribution>()
                : new ArrayList<DamageContribution>(removed.values());
    }

    public synchronized void clear() { byVictim.clear(); }
    public synchronized int getTrackedVictimCount() { return byVictim.size(); }
}
