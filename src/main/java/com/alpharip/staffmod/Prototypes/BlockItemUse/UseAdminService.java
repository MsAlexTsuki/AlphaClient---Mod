package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseAdminService {
    private final UsePermission permission;
    private final UseRuleRegistry rules;
    public UseAdminService(UsePermission p, UseRuleRegistry r) {
        permission=p;
        rules=r;
    }
    public UseRuleValidation register(String actor, UseRule rule) {
        if(!permission.canManage(actor))return new UseRuleValidation(java.util.Collections.singletonList("Management permission denied"));
        return rules.register(rule);
    }
    public boolean remove(String actor, String id) {
        return permission.canManage(actor)&&rules.remove(id);
    }
}
