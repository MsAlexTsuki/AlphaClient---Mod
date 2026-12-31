package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionPolicyService {
    private final InteractionProfileManager profiles;
    private final InteractionProfileApplier applier=new InteractionProfileApplier();
    private final InteractionRuleRegistry rules;
    public InteractionPolicyService(InteractionProfileManager p, InteractionRuleRegistry r) {
        profiles=p;
        rules=r;
    }
    public boolean activate(String id) {
        InteractionProfile p=profiles.get(id);
        if(p==null)return false;
        applier.apply(p, rules);
        return true;
    }
}
