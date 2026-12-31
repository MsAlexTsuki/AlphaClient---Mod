package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropProfileService {
    private final DropProfileManager profiles;
    private final DropRuleRegistry rules;
    private final DropProfileApplier applier=new DropProfileApplier();
    public DropProfileService(DropProfileManager p, DropRuleRegistry r) {
        profiles=p;
        rules=r;
    }
    public boolean activate(String id) {
        DropProfile p=profiles.get(id);
        if(p==null)return false;
        if(!new DropProfileValidator().validate(p).isEmpty())return false;
        applier.apply(p, rules);
        return true;
    }
}
