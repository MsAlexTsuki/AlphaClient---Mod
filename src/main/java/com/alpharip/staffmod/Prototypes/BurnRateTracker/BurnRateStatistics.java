package com.alpharip.staffmod.Prototypes.BurnRateTracker;
/** Immutable aggregate over retained completed lives. */
public final class BurnRateStatistics {
    private final int lives,gaps,potions,pearls,kills;
    public BurnRateStatistics(int lives,int gaps,int potions,int pearls,int kills) {
        if(lives<0||gaps<0||potions<0||pearls<0||kills<0) throw new IllegalArgumentException("Negative statistics");
        this.lives=lives;this.gaps=gaps;this.potions=potions;this.pearls=pearls;this.kills=kills;
    }
    public int getLives(){return lives;}
    public int getGaps(){return gaps;}
    public int getPotions(){return potions;}
    public int getPearls(){return pearls;}
    public int getKills(){return kills;}
    public int getConsumables(){return gaps+potions+pearls;}
    public double getAverageItemsPerKill(){return kills==0?0D:(double)getConsumables()/kills;}
}
