package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.Collections;

/** Management facade that enforces the configured permission provider. */
public final class ContainerAccessAdminService {
    private final ContainerAccessPermission permission;
    private final ContainerAccessRuleRegistry registry;

    public ContainerAccessAdminService(
            ContainerAccessPermission permission, ContainerAccessRuleRegistry registry) {
        if (permission == null || registry == null) {
            throw new IllegalArgumentException("Permission provider and registry are required.");
        }
        this.permission = permission;
        this.registry = registry;
    }

    public ContainerAccessRuleValidation register(String actorId, ContainerAccessRule rule) {
        if (actorId == null || actorId.trim().isEmpty() || !permission.canManage(actorId)) {
            return new ContainerAccessRuleValidation(
                    Collections.singletonList("Management permission denied."));
        }
        return registry.register(rule);
    }

    public boolean remove(String actorId, String ruleId) {
        return actorId != null && !actorId.trim().isEmpty()
                && permission.canManage(actorId) && registry.remove(ruleId);
    }
}
