package com.alpharip.staffmod.prototypes.blockitemuse;

/** Immutable normalized facts for one item-use attempt. */
public final class UseContext {
    private final String id;
    private final long time;
    private final UseActor actor;
    private final UseItem item;
    private final UseTarget target;
    private final UseAction action;
    private final UseHand hand;
    private final UsePhase phase;

    public UseContext(String id, long time, UseActor actor, UseItem item, UseTarget target,
            UseAction action, UseHand hand, UsePhase phase) {
        this.id = id == null ? "" : id.trim();
        this.time = time;
        this.actor = actor;
        this.item = item;
        this.target = target;
        this.action = action;
        this.hand = hand == null ? UseHand.UNKNOWN : hand;
        this.phase = phase == null ? UsePhase.UNKNOWN : phase;
    }

    public String getEventId() { return id; }
    public long getTimestamp() { return time; }
    public UseActor getActor() { return actor; }
    public UseItem getItem() { return item; }
    public UseTarget getTarget() { return target; }
    public UseAction getAction() { return action; }
    public UseHand getHand() { return hand; }
    public UsePhase getPhase() { return phase; }

    public boolean isValid() {
        return !id.isEmpty() && time >= 0L && actor != null
                && !actor.getId().trim().isEmpty() && item != null
                && !item.getId().trim().isEmpty() && item.getAmount() > 0
                && target != null && action != null;
    }
}
