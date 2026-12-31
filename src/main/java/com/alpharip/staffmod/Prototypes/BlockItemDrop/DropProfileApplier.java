package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropProfileApplier {
    public void apply(DropProfile p, DropRuleRegistry r) {
        if(p==null||r==null)throw new IllegalArgumentException();
        r.replaceAll(p.getRules());
    }
}
