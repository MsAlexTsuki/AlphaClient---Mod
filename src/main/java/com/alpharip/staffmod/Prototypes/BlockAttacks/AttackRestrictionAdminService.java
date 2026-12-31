package com.alpharip.staffmod.Prototypes.BlockAttacks;

import java.util.Collections;
import java.util.List;

public final class AttackRestrictionAdminService {
    private final AttackRestrictionService service;
    private final AttackPermission permissions;

    public AttackRestrictionAdminService(AttackRestrictionService service, AttackPermission permissions) {
        if (service == null || permissions == null) {
            throw new IllegalArgumentException("Service and permission provider are required");
        }
        this.service = service;
        this.permissions = permissions;
    }

    public AttackRuleValidation add(String actor, AttackRestrictionRule rule) {
        if (!permissions.mayManageRestrictions(actor)) {
            return new AttackRuleValidation(Collections.singletonList("Permission denied."));
        }
        return service.registry().register(rule);
    }

    public AttackRuleValidation replaceAll(String actor, List<AttackRestrictionRule> rules) {
        if (!permissions.mayManageRestrictions(actor)) {
            return new AttackRuleValidation(Collections.singletonList("Permission denied."));
        }
        return service.replaceRules(rules);
    }

    public boolean remove(String actor, String id) {
        return permissions.mayManageRestrictions(actor) && service.registry().remove(id);
    }
}
