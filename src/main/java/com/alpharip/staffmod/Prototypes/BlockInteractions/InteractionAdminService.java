package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.Collections;

/** Permission-gated rule administration. */
public final class InteractionAdminService {
    private final InteractionPermission permission;
    private final InteractionRuleRegistry rules;

    public InteractionAdminService(InteractionPermission permission, InteractionRuleRegistry rules) {
        if (permission == null || rules == null) {
            throw new IllegalArgumentException("Permission provider and rule registry are required.");
        }
        this.permission = permission;
        this.rules = rules;
    }

    public InteractionRuleValidation register(String actor, InteractionRule rule) {
        if (!permission.canManage(actor)) {
            return new InteractionRuleValidation(
                    Collections.singletonList("Management permission denied"));
        }
        return rules.register(rule);
    }

    public InteractionRuleValidation replaceAll(String actor, java.util.List<InteractionRule> replacement) {
        if (!permission.canManage(actor)) {
            return new InteractionRuleValidation(
                    Collections.singletonList("Management permission denied"));
        }
        return rules.replaceAll(replacement);
    }

    public boolean remove(String actor, String id) {
        return permission.canManage(actor) && rules.remove(id);
    }
}
