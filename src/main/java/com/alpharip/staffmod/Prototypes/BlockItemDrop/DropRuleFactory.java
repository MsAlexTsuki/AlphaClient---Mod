package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRuleFactory {
    public DropRule denyAll(String id, String name) {
        return new DropRuleBuilder(id, name).action(DropAction.DROP).decision(DropDecision.DENY).priority(100).reason("Item drops are restricted by policy").build();
    }
    public DropRule denyCategory(String id, String name, DropItemCategory c, int priority) {
        return new DropRuleBuilder(id, name).category(c).decision(DropDecision.DENY).priority(priority).reason("Item category restricted by policy").build();
    }
    public DropRule allowItem(String id, String name, String item, int priority) {
        return new DropRuleBuilder(id, name).item(item).decision(DropDecision.ALLOW).priority(priority).reason("Item explicitly allowed by policy").build();
    }
}
