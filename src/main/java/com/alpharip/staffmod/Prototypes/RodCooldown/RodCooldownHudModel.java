package com.alpharip.staffmod.prototypes.rodcooldown;

public final class RodCooldownHudModel {
    private final RodCooldownConfig config;
    private final RodCooldownHudPosition position;
    public RodCooldownHudModel(RodCooldownConfig config, RodCooldownHudPosition position) {
        this.config = config;
        this.position = position;
    }
    public boolean isVisible() { return config.isHudEnabled(); }
    public int getX() { return position.getX(); }
    public int getY() { return position.getY(); }
    public String getText(RodCooldownSnapshot snapshot) {
        return RodCooldownFormatter.status(snapshot, config.isShowMilliseconds());
    }
    public int getColor(RodCooldownSnapshot snapshot) {
        return snapshot != null && snapshot.isReady() ? 0xFF55FF55 : 0xFFFFC83D;
    }
}
