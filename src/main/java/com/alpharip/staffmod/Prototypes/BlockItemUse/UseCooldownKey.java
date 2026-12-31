package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseCooldownKey {
    private final String actor, item;
    private final UseAction action;
    private final UseHand hand;
    public UseCooldownKey(UseContext c) {
        actor=c.getActor().getId();
        item=c.getItem().getId();
        action=c.getAction();
        hand=c.getHand();
    }
    public String toString() {
        return actor+'|'+item+'|'+action+'|'+hand;
    }
    public int hashCode() {
        return toString().hashCode();
    }
    public boolean equals(Object o) {
        return o instanceof UseCooldownKey&&toString().equals(o.toString());
    }
}
