package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionPersistenceService {
    private final InteractionStore store;
    public InteractionPersistenceService(InteractionStore s) {
        store=s;
    }
    public void save(InteractionModule m) {
        store.save(m.snapshot());
    }
    public void restoreRules(InteractionSnapshot s, InteractionRuleRegistry r) {
        if(s!=null&&r!=null)r.replaceAll(s.getRules());
    }
}
