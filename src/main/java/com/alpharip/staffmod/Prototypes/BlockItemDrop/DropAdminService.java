package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropAdminService {
    private final DropPermission permission;
    private final DropRuleRegistry rules;
    public DropAdminService(DropPermission p, DropRuleRegistry r) {
        permission=p;
        rules=r;
    }
    public DropRuleValidation register(String actor, DropRule r) {
        if(!permission.canManage(actor))return new DropRuleValidation(java.util.Collections.singletonList("Management permission denied"));
        return rules.register(r);
    }
    public boolean remove(String actor, String id) {
        return permission.canManage(actor)&&rules.remove(id);
    }
}
