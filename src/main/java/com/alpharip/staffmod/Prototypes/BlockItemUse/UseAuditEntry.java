package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseAuditEntry {
    private final String event, actor, item, target, rule;
    private final long time;
    private final UseAction action;
    private final UseHand hand;
    private final UsePhase phase;
    private final UseDecision decision;
    private final UseReason reason;
    public UseAuditEntry(UseContext c, UseResult r) {
        event=c.getEventId();
        actor=c.getActor().getId();
        item=c.getItem().getId();
        target=c.getTarget().getId();
        time=c.getTimestamp();
        action=c.getAction();
        hand=c.getHand();
        phase=c.getPhase();
        decision=r.getDecision();
        reason=r.getReason();
        rule=r.getRule();
    }
    public String getEvent() {
        return event;
    }
    public String getActor() {
        return actor;
    }
    public String getItem() {
        return item;
    }
    public String getTarget() {
        return target;
    }
    public long getTime() {
        return time;
    }
    public UseAction getAction() {
        return action;
    }
    public UseHand getHand() {
        return hand;
    }
    public UsePhase getPhase() {
        return phase;
    }
    public UseDecision getDecision() {
        return decision;
    }
    public UseReason getReason() {
        return reason;
    }
    public String getRule() {
        return rule;
    }
}
