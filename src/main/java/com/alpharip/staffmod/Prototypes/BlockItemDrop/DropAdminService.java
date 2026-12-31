package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.Collections;
import java.util.List;

/** Permission-gated rule administration. */
public final class DropAdminService {
    private final DropPermission permission;
    private final DropRuleRegistry rules;

    public DropAdminService(DropPermission permission, DropRuleRegistry rules) {
        if (permission == null || rules == null) {
            throw new IllegalArgumentException("Permission provider and rule registry are required.");
        }
        this.permission = permission;
        this.rules = rules;
    }

    public DropRuleValidation register(String actor, DropRule rule) {
        if (!permission.canManage(actor)) {
            return new DropRuleValidation(
                    Collections.singletonList("Management permission denied"));
        }
        return rules.register(rule);
    }

    public DropRuleValidation replaceAll(String actor, List<DropRule> replacement) {
        if (!permission.canManage(actor)) {
            return new DropRuleValidation(
                    Collections.singletonList("Management permission denied"));
        }
        return rules.replaceAll(replacement);
    }

    public boolean remove(String actor, String id) {
        return permission.canManage(actor) && rules.remove(id);
    }
}
