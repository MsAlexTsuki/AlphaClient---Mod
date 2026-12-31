package com.alpharip.staffmod.prototypes.blockinteractions;

/** Builds common allow and deny rules for one interaction action. */
public final class InteractionRuleFactory {
    public InteractionRule deny(
            String id,
            String name,
            InteractionAction action,
            int priority) {
        return new InteractionRuleBuilder(id, name)
                .action(action)
                .decision(InteractionDecision.DENY)
                .priority(priority)
                .reason("Denied by configured block interaction policy")
                .build();
    }

    public InteractionRule allow(
            String id,
            String name,
            InteractionAction action,
            int priority) {
        return new InteractionRuleBuilder(id, name)
                .action(action)
                .decision(InteractionDecision.ALLOW)
                .priority(priority)
                .reason("Allowed by configured block interaction policy")
                .build();
    }
}
