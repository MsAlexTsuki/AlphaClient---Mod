package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
public final class AttackRestrictionStatistics {
    public final long allowed, blocked;
    public final Map<AttackType, Long> byType;
    public AttackRestrictionStatistics(List<AttackRestrictionRecord> records) {
        long a=0, b=0;
        Map<AttackType, Long>m=new EnumMap<AttackType, Long>(AttackType.class);
        for(AttackRestrictionRecord r:records) {
            if(r.decision==AttackDecision.ALLOW)a++;
            else b++;
            Long n=m.get(r.type);
            m.put(r.type, n==null?1:n+1);
        }
        allowed=a;
        blocked=b;
        byType=Collections.unmodifiableMap(m);
    }
}
