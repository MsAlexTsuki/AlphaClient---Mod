package com.alpharip.staffmod.Prototypes.BlockAttacks;
/** Connects game events to the policy engine without coupling the engine to a game API. */
public final class AttackEventBridge {
    private final AttackRestrictionService service;
    private final AttackEventAdapter adapter;
    public AttackEventBridge(AttackRestrictionService s, AttackEventAdapter a) {
        service=s;
        adapter=a;
    }
    public AttackRestrictionResult onAttack(Object event) {
        AttackContext c=adapter.toContext(event);
        AttackRestrictionResult r=service.evaluate(c);
        if(r.isBlocked())adapter.cancel(event);
        return r;
    }
}
