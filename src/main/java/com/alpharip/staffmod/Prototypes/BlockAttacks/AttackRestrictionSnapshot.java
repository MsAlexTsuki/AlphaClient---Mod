package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
public final class AttackRestrictionSnapshot {
    public final boolean enabled, defaultAllow;
    public final List<AttackRestrictionRule> rules;
    public final List<AttackRestrictionRecord> records;
    public final long sequence;
    public AttackRestrictionSnapshot(boolean e, boolean d, List<AttackRestrictionRule>r, List<AttackRestrictionRecord>h, long s) {
        enabled=e;
        defaultAllow=d;
        rules=Collections.unmodifiableList(new ArrayList<AttackRestrictionRule>(r));
        records=Collections.unmodifiableList(new ArrayList<AttackRestrictionRecord>(h));
        sequence=s;
    }
}
