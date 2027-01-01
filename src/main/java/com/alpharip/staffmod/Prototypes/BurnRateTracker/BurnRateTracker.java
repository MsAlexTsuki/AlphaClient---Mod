package com.alpharip.staffmod.Prototypes.BurnRateTracker;
/** Compatibility facade preserving the original manual-counter API. */
public final class BurnRateTracker {
    private final BurnRateTrackerService service;
    private long sequence,clock;
    public BurnRateTracker(){this(BurnRateSettings.defaults());}
    public BurnRateTracker(BurnRateSettings settings){service=new BurnRateTrackerService(settings);}
    public void resetLife(){service.startLife(++clock);}
    public void recordGap(){record(BurnRateItem.GAP);}
    public void recordPotion(){record(BurnRateItem.POTION);}
    public void recordPearl(){record(BurnRateItem.PEARL);}
    public void recordKill(){service.accept(BurnRateEvent.kill(nextId(),++clock));}
    public int getGaps(){return current().getGaps();}
    public int getPotions(){return current().getPotions();}
    public int getPearls(){return current().getPearls();}
    public int getKills(){return current().getKills();}
    public double getItemsPerKill(){return current().getItemsPerKill();}
    public BurnRateTrackerService getService(){return service;}
    private void record(BurnRateItem item){service.accept(BurnRateEvent.consumed(nextId(),item,1,++clock));}
    private BurnRateLifeSnapshot current(){return service.getActiveLife(++clock);}
    private String nextId(){return "manual-"+(++sequence);}
}
