package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRuleFactory {
    public InteractionRule deny(String id, String name, InteractionAction a, int priority) {
        return new InteractionRuleBuilder(id, name).action(a).decision(InteractionDecision.DENY).priority(priority).reason("Denied by configured block interaction policy").build();
    }
    public InteractionRule allow(String id, String name, InteractionAction a, int priority) {
        return new InteractionRuleBuilder(id, name).action(a).decision(InteractionDecision.ALLOW).priority(priority).reason("Allowed by configured block interaction policy").build();
    }
}
