package com.alpharip.staffmod.Prototypes.BurnRateTracker;
/** Filters for completed-life history; -1 disables the maximum-consumables filter. */
public final class BurnRateQuery {
    private final int minimumKills, maximumConsumables, limit;
    public BurnRateQuery(int minimumKills,int maximumConsumables,int limit) {
        if(minimumKills<0 || maximumConsumables< -1 || limit<0) throw new IllegalArgumentException("Invalid query");
        this.minimumKills=minimumKills; this.maximumConsumables=maximumConsumables; this.limit=limit;
    }
    public static BurnRateQuery all(){return new BurnRateQuery(0,-1,0);}
    public int getMinimumKills(){return minimumKills;}
    public int getMaximumConsumables(){return maximumConsumables;}
    public int getLimit(){return limit;}
    public boolean matches(BurnRateLifeSnapshot life) {
        return life!=null && life.getKills()>=minimumKills &&
                (maximumConsumables<0 || life.getConsumables()<=maximumConsumables);
    }
}
