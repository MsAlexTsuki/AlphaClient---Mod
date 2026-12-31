package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionAdminService {
    private final InteractionPermission permission;
    private final InteractionRuleRegistry rules;
    public InteractionAdminService(InteractionPermission p, InteractionRuleRegistry r) {
        permission=p;
        rules=r;
    }
    public InteractionRuleValidation register(String actor, InteractionRule r) {
        if(!permission.canManage(actor))return new InteractionRuleValidation(java.util.Collections.singletonList("Management permission denied"));
        return rules.register(r);
    }
    public boolean remove(String actor, String id) {
        return permission.canManage(actor)&&rules.remove(id);
    }
}
