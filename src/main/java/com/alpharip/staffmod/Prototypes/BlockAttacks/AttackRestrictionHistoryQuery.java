package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
public final class AttackRestrictionHistoryQuery {
    public List<AttackRestrictionRecord> apply(List<AttackRestrictionRecord> source, AttackRestrictionQuery q) {
        List<AttackRestrictionRecord>out=new ArrayList<AttackRestrictionRecord>();
        for(AttackRestrictionRecord r:source)if(q==null||((q.decision==null||q.decision==r.decision)&&(q.type==null||q.type==r.type)&&(q.playerId.isEmpty()||q.playerId.equals(r.attackerId)||q.playerId.equals(r.targetId))))out.add(r);
        return Collections.unmodifiableList(out);
    }
}
