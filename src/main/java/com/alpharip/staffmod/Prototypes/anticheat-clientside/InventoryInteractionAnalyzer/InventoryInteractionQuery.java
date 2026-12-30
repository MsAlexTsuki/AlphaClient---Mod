package com.alpharip.staffmod.staffops.ideas;

/** Optional exact filters for selecting records from an immutable snapshot. */
public final class InventoryInteractionQuery {
    private final String actionType;
    private final Integer slot;
    private final Long fromMillis, toMillis;
    public InventoryInteractionQuery(String actionType,Integer slot,Long fromMillis,Long toMillis) {
        this.actionType=actionType==null?null:actionType.trim();
        this.slot=slot; this.fromMillis=fromMillis; this.toMillis=toMillis;
    }
    public String getActionType(){return actionType;}
    public Integer getSlot(){return slot;}
    public Long getFromMillis(){return fromMillis;}
    public Long getToMillis(){return toMillis;}
}
