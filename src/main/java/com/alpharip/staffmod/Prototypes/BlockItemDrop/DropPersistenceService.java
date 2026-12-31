package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropPersistenceService {
    private final DropStore store;
    public DropPersistenceService(DropStore s) {
        store=s;
    }
    public void save(DropModule m) {
        store.save(m.snapshot());
    }
    public void restoreRules(DropSnapshot s, DropRuleRegistry r) {
        if(s!=null&&r!=null)r.replaceAll(s.getRules());
    }
}
