package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
public final class AttackRestrictionHistory {
    private final List<AttackRestrictionRecord> records=new ArrayList<AttackRestrictionRecord>();
    public synchronized void add(AttackRestrictionRecord r, int max) {
        records.add(r);
        while(records.size()>max)records.remove(0);
    }
    public synchronized List<AttackRestrictionRecord> list() {
        return Collections.unmodifiableList(new ArrayList<AttackRestrictionRecord>(records));
    }
    public synchronized void clear() {
        records.clear();
    }
}
