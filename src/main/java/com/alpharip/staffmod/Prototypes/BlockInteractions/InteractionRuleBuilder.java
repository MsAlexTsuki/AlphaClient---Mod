package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRuleBuilder {
    private String id, name, actor, group, world, dim, block, region, reason;
    private InteractionAction action;
    private InteractionDecision decision=InteractionDecision.DENY;
    private int priority;
    private boolean enabled=true;
    public InteractionRuleBuilder(String id, String name) {
        this.id=id;
        this.name=name;
    }
    public InteractionRuleBuilder actor(String v) {
        actor=v;
        return this;
    }
    public InteractionRuleBuilder group(String v) {
        group=v;
        return this;
    }
    public InteractionRuleBuilder world(String v) {
        world=v;
        return this;
    }
    public InteractionRuleBuilder dimension(String v) {
        dim=v;
        return this;
    }
    public InteractionRuleBuilder block(String v) {
        block=v;
        return this;
    }
    public InteractionRuleBuilder region(String v) {
        region=v;
        return this;
    }
    public InteractionRuleBuilder action(InteractionAction v) {
        action=v;
        return this;
    }
    public InteractionRuleBuilder decision(InteractionDecision v) {
        decision=v;
        return this;
    }
    public InteractionRuleBuilder priority(int v) {
        priority=v;
        return this;
    }
    public InteractionRuleBuilder enabled(boolean v) {
        enabled=v;
        return this;
    }
    public InteractionRuleBuilder reason(String v) {
        reason=v;
        return this;
    }
    public InteractionRule build() {
        return new InteractionRule(id, name, actor, group, world, dim, block, region, action, decision, priority, enabled, reason);
    }
}
