package com.alpharip.staffmod.prototypes.blockitemuse;

/** Builds common deny-item, deny-action and allow-item rule templates. */
public final class UseRuleFactory {
    public UseRule denyItem(String id, String name, String itemId, int priority) {
        return new UseRuleBuilder(id, name)
                .item(itemId)
                .decision(UseDecision.DENY)
                .priority(priority)
                .reason("Item use restricted")
                .build();
    }

    public UseRule denyAction(String id, String name, UseAction action, int priority) {
        return new UseRuleBuilder(id, name)
                .action(action)
                .decision(UseDecision.DENY)
                .priority(priority)
                .reason("Action restricted")
                .build();
    }

    public UseRule allowItem(String id, String name, String itemId, int priority) {
        return new UseRuleBuilder(id, name)
                .item(itemId)
                .decision(UseDecision.ALLOW)
                .priority(priority)
                .reason("Item explicitly allowed")
                .build();
    }
}
