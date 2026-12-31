package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.Set;

/** Matches every configured container rule scope against one validated context. */
public final class ContainerAccessRuleMatcher {
    public boolean matches(ContainerAccessRule rule, ContainerAccessContext context) {
        if (rule == null || context == null || !rule.isEnabled()
                || !context.isValid() || !rule.getActions().contains(context.getAction())) {
            return false;
        }

        ContainerAccessSubject subject = context.getSubject();
        ContainerAccessTarget target = context.getTarget();

        if (!rule.getPlayers().isEmpty() && !rule.getPlayers().contains(subject.getId())) {
            return false;
        }
        if (!rule.getGroups().isEmpty()
                && !intersects(rule.getGroups(), subject.getGroups())) {
            return false;
        }
        if (!rule.getRoles().isEmpty()
                && !intersects(rule.getRoles(), subject.getRoles())) {
            return false;
        }
        if (!rule.getTypes().isEmpty() && !rule.getTypes().contains(target.getType())) {
            return false;
        }
        if (!rule.getWorlds().isEmpty() && !rule.getWorlds().contains(target.getWorld())) {
            return false;
        }
        if (!rule.getDimensions().isEmpty()
                && !rule.getDimensions().contains(target.getDimension())) {
            return false;
        }
        if (!rule.getRegions().isEmpty() && !rule.getRegions().contains(target.getRegion())) {
            return false;
        }

        return !rule.isOwnerOnly() || subject.getId().equals(target.getOwner());
    }

    private boolean intersects(Set<String> first, Set<String> second) {
        for (String value : first) {
            if (second.contains(value)) {
                return true;
            }
        }
        return false;
    }
}
