package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
/** Optional per-attacker cooldown guard, independent of policy rules. */
public final class AttackCooldownTracker {
    private final Map<String, Long>last=new HashMap<String, Long>();
    public synchronized boolean isCoolingDown(String id, long now, long interval) {
        Long previous=last.get(id);
        if(previous!=null&&now-previous<interval)return true;
        last.put(id, now);
        return false;
    }
    public synchronized void clear() {
        last.clear();
    }
}
