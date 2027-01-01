package com.alpharip.staffmod.Prototypes.BurnRateTracker;
/** Renderer-independent presentation values for a future HUD adapter. */
public final class BurnRateHudModel {
    private final boolean visible;
    private final BurnRateLifeSnapshot life;
    public BurnRateHudModel(boolean visible,BurnRateLifeSnapshot life) {
        if(life==null) throw new IllegalArgumentException("Life snapshot required");
        this.visible=visible;this.life=life;
    }
    public boolean isVisible(){return visible;}
    public int getGaps(){return life.getGaps();}
    public int getPotions(){return life.getPotions();}
    public int getPearls(){return life.getPearls();}
    public int getKills(){return life.getKills();}
    public double getItemsPerKill(){return life.getItemsPerKill();}
}
