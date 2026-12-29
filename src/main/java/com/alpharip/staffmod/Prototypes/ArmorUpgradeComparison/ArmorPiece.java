package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;

/** Caller-supplied normalized armor measurements; no Minecraft item lookup is performed. */
public final class ArmorPiece {
    private final String itemId;
    private final ArmorSlot slot;
    private final double protection;
    private final int durabilityRemaining;
    private final int maximumDurability;
    public ArmorPiece(String itemId, ArmorSlot slot, double protection, int remaining, int maximum) {
        this.itemId=itemId; this.slot=slot; this.protection=protection;
        this.durabilityRemaining=remaining; this.maximumDurability=maximum;
    }
    public String getItemId(){return itemId;} public ArmorSlot getSlot(){return slot;}
    public double getProtection(){return protection;} public int getDurabilityRemaining(){return durabilityRemaining;}
    public int getMaximumDurability(){return maximumDurability;}
    public double getDurabilityRatio(){return maximumDurability<=0?0.0:(double)durabilityRemaining/maximumDurability;}
}