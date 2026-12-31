package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionProfileApplier {
    public void apply(InteractionProfile p, InteractionRuleRegistry r) {
        if(p==null||r==null)throw new IllegalArgumentException();
        r.replaceAll(p.getRules());
    }
}
