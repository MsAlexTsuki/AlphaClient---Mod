package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRuleBuilder {
    private String id, name, actor, group, world, dim, item, region, reason;
    private DropItemCategory category;
    private DropGameMode mode;
    private DropAction action;
    private DropCause cause;
    private DropDecision decision=DropDecision.DENY;
    private int min=1, max=Integer.MAX_VALUE, priority;
    private boolean enabled=true;
    public DropRuleBuilder(String id, String name) {
        this.id=id;
        this.name=name;
    }
    public DropRuleBuilder actor(String v) {
        actor=v;
        return this;
    }
    public DropRuleBuilder group(String v) {
        group=v;
        return this;
    }
    public DropRuleBuilder world(String v) {
        world=v;
        return this;
    }
    public DropRuleBuilder dimension(String v) {
        dim=v;
        return this;
    }
    public DropRuleBuilder item(String v) {
        item=v;
        return this;
    }
    public DropRuleBuilder region(String v) {
        region=v;
        return this;
    }
    public DropRuleBuilder category(DropItemCategory v) {
        category=v;
        return this;
    }
    public DropRuleBuilder gameMode(DropGameMode v) {
        mode=v;
        return this;
    }
    public DropRuleBuilder action(DropAction v) {
        action=v;
        return this;
    }
    public DropRuleBuilder cause(DropCause v) {
        cause=v;
        return this;
    }
    public DropRuleBuilder decision(DropDecision v) {
        decision=v;
        return this;
    }
    public DropRuleBuilder amount(int a, int b) {
        min=a;
        max=b;
        return this;
    }
    public DropRuleBuilder priority(int v) {
        priority=v;
        return this;
    }
    public DropRuleBuilder enabled(boolean v) {
        enabled=v;
        return this;
    }
    public DropRuleBuilder reason(String v) {
        reason=v;
        return this;
    }
    public DropRule build() {
        return new DropRule(id, name, actor, group, world, dim, item, region, category, mode, action, cause, decision, min, max, priority, enabled, reason);
    }
}
