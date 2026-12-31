package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseRuleFactory {
    public UseRule denyItem(String id, String name, String item, int priority) {
        return new UseRuleBuilder(id, name).item(item).decision(UseDecision.DENY).priority(priority).reason("Item use restricted").build();
    }
    public UseRule denyAction(String id, String name, UseAction action, int priority) {
        return new UseRuleBuilder(id, name).action(action).decision(UseDecision.DENY).priority(priority).reason("Action restricted").build();
    }
    public UseRule allowItem(String id, String name, String item, int priority) {
        return new UseRuleBuilder(id, name).item(item).decision(UseDecision.ALLOW).priority(priority).reason("Item explicitly allowed").build();
    }
}
