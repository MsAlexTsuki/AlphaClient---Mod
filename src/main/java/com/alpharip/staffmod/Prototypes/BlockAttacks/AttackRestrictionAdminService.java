package com.alpharip.staffmod.Prototypes.BlockAttacks;
public final class AttackRestrictionAdminService {
    private final AttackRestrictionService service;
    private final AttackPermission permissions;
    public AttackRestrictionAdminService(AttackRestrictionService s, AttackPermission p) {
        service=s;
        permissions=p;
    }
    public AttackRuleValidation add(String actor, AttackRestrictionRule rule) {
        if(!permissions.mayManageRestrictions(actor))return new AttackRuleValidation(java.util.Collections.singletonList("Permission denied."));
        return service.registry().register(rule);
    }
    public boolean remove(String actor, String id) {
        return permissions.mayManageRestrictions(actor)&&service.registry().remove(id);
    }
}
