package com.alpharip.staffmod.prototypes.blockitemuse;

/** Matches every populated item-use rule criterion against one validated context. */
public final class UseRuleMatcher {
    public boolean matches(UseRule rule, UseContext context) {
        if (rule == null || context == null || !rule.isEnabled() || !context.isValid()) {
            return false;
        }

        UseActor actor = context.getActor();
        UseItem item = context.getItem();
        UseTarget target = context.getTarget();

        if (rule.getActor() != null && !rule.getActor().equals(actor.getId())) {
            return false;
        }
        if (rule.getGroup() != null && !actor.getGroups().contains(rule.getGroup())) {
            return false;
        }
        if (rule.getItem() != null && !rule.getItem().equals(item.getId())) {
            return false;
        }
        if (rule.getWorld() != null && !rule.getWorld().equals(target.getWorld())) {
            return false;
        }
        if (rule.getDimension() != null
                && !rule.getDimension().equals(target.getDimension())) {
            return false;
        }
        if (rule.getRegion() != null && !rule.getRegion().equals(target.getRegion())) {
            return false;
        }
        if (rule.getTarget() != null && !rule.getTarget().equals(target.getId())) {
            return false;
        }
        if (rule.getCategory() != null && rule.getCategory() != item.getCategory()) {
            return false;
        }
        if (rule.getMode() != null && rule.getMode() != actor.getMode()) {
            return false;
        }
        if (rule.getAction() != null && rule.getAction() != context.getAction()) {
            return false;
        }
        if (rule.getHand() != null && rule.getHand() != context.getHand()) {
            return false;
        }
        if (rule.getPhase() != null && rule.getPhase() != context.getPhase()) {
            return false;
        }
        if (rule.getTargetType() != null && rule.getTargetType() != target.getType()) {
            return false;
        }

        return item.getAmount() >= rule.getMin() && item.getAmount() <= rule.getMax();
    }
}
