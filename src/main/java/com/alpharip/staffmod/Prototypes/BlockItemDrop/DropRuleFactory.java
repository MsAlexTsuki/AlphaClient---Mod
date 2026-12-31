package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Builds common item-drop policy rules with explicit defaults. */
public final class DropRuleFactory {
    public DropRule denyAll(String id, String name) {
        return new DropRuleBuilder(id, name)
                .action(DropAction.DROP)
                .decision(DropDecision.DENY)
                .priority(100)
                .reason("Item drops are restricted by policy")
                .build();
    }

    public DropRule denyCategory(
            String id,
            String name,
            DropItemCategory category,
            int priority) {
        if (category == null) {
            throw new IllegalArgumentException("Item category is required.");
        }
        return new DropRuleBuilder(id, name)
                .category(category)
                .decision(DropDecision.DENY)
                .priority(priority)
                .reason("Item category restricted by policy")
                .build();
    }

    public DropRule allowItem(String id, String name, String itemId, int priority) {
        return new DropRuleBuilder(id, name)
                .item(itemId)
                .decision(DropDecision.ALLOW)
                .priority(priority)
                .reason("Item explicitly allowed by policy")
                .build();
    }
}
