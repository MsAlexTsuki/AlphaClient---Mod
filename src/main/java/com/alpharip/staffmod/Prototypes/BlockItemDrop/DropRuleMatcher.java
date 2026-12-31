package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Matches a drop rule against normalized actor, item, location and action facts. */
public final class DropRuleMatcher {
    public boolean matches(DropRule rule, DropContext context) {
        if (rule == null || context == null || !rule.isEnabled() || !context.isValid()) {
            return false;
        }

        DropActor actor = context.getActor();
        DropItem item = context.getItem();
        DropLocation location = context.getLocation();

        if (rule.getActorId() != null && !rule.getActorId().equals(actor.getId())) {
            return false;
        }
        if (rule.getGroup() != null && !actor.getGroups().contains(rule.getGroup())) {
            return false;
        }
        if (rule.getWorld() != null && !rule.getWorld().equals(location.getWorld())) {
            return false;
        }
        if (rule.getDimension() != null
                && !rule.getDimension().equals(location.getDimension())) {
            return false;
        }
        if (rule.getItemId() != null && !rule.getItemId().equals(item.getItemId())) {
            return false;
        }
        if (rule.getRegion() != null && !rule.getRegion().equals(location.getRegion())) {
            return false;
        }
        if (rule.getCategory() != null && rule.getCategory() != item.getCategory()) {
            return false;
        }
        if (rule.getGameMode() != null && rule.getGameMode() != actor.getGameMode()) {
            return false;
        }
        if (rule.getAction() != null && rule.getAction() != context.getAction()) {
            return false;
        }
        if (rule.getCause() != null && rule.getCause() != context.getCause()) {
            return false;
        }

        return item.getAmount() >= rule.getMinAmount()
                && item.getAmount() <= rule.getMaxAmount();
    }
}
