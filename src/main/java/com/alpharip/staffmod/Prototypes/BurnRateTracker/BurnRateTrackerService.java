package com.alpharip.staffmod.Prototypes.BurnRateTracker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
/** Coordinates events, lives, session totals and bounded history. */
public final class BurnRateTrackerService {
    private static final int MAX_EVENT_IDS=2048;
    private final BurnRateSettings settings;
    private final BurnRateHistory history;
    private final Set<String> eventIds=new LinkedHashSet<String>();
    private BurnRateLifeTracker activeLife;
    private long sessionStartedAt=-1L,nextLifeNumber=1L;
    private int sessionGaps,sessionPotions,sessionPearls,sessionKills,completedLives;
    public BurnRateTrackerService(BurnRateSettings settings) {
        if(settings==null) throw new IllegalArgumentException("Settings required");
        this.settings=settings;this.history=new BurnRateHistory(settings.getMaximumHistory());
    }
    public synchronized boolean accept(BurnRateEvent event) {
        if(!settings.isEnabled()||event==null||!remember(event.getEventId())) return false;
        if(sessionStartedAt<0L) sessionStartedAt=event.getTimestamp();
        switch(event.getType()) {
            case LIFE_STARTED: startLife(event.getTimestamp()); return true;
            case LIFE_ENDED: finishLife(event.getTimestamp()); return true;
            case ITEM_CONSUMED:
                ensureLife(event.getTimestamp());activeLife.record(event.getItem(),event.getAmount());
                addSessionItem(event.getItem(),event.getAmount());return true;
            case KILL:
                if(settings.isCountKills()){ensureLife(event.getTimestamp());activeLife.recordKill();sessionKills=add(sessionKills,1);}
                return true;
            default:return false;
        }
    }
    public synchronized BurnRateLifeSnapshot startLife(long time) {
        if(time<0L) throw new IllegalArgumentException("Invalid timestamp");
        if(activeLife!=null) finishLife(time);
        activeLife=new BurnRateLifeTracker(nextLifeNumber++,time);
        if(sessionStartedAt<0L) sessionStartedAt=time;
        return activeLife.snapshot();
    }
    public synchronized BurnRateLifeSnapshot finishLife(long time) {
        if(activeLife==null) return null;
        BurnRateLifeSnapshot result=activeLife.end(time);
        history.add(result);completedLives++;activeLife=null;return result;
    }
    public synchronized BurnRateLifeSnapshot getActiveLife(long now) {
        ensureLife(now);return activeLife.snapshot();
    }
    public synchronized List<BurnRateLifeSnapshot> query(BurnRateQuery query) {
        if(query==null) throw new IllegalArgumentException("Query required");
        List<BurnRateLifeSnapshot> result=new ArrayList<BurnRateLifeSnapshot>();
        for(BurnRateLifeSnapshot life:history.getNewestFirst()) {
            if(query.matches(life)){result.add(life);if(query.getLimit()>0&&result.size()>=query.getLimit())break;}
        }
        return Collections.unmodifiableList(result);
    }
    public synchronized BurnRateSessionSummary getSessionSummary(long now) {
        if(now<0L) throw new IllegalArgumentException("Invalid timestamp");
        if(sessionStartedAt<0L) return new BurnRateSessionSummary(now,now,0,0,0,0,0,null);
        return new BurnRateSessionSummary(sessionStartedAt,Math.max(now,sessionStartedAt),completedLives,
                sessionGaps,sessionPotions,sessionPearls,sessionKills,activeLife==null?null:activeLife.snapshot());
    }
    public synchronized BurnRateStatistics getRetainedStatistics() {
        int gaps=0,potions=0,pearls=0,kills=0;
        for(BurnRateLifeSnapshot life:history.getNewestFirst()) {
            gaps=add(gaps,life.getGaps());potions=add(potions,life.getPotions());
            pearls=add(pearls,life.getPearls());kills=add(kills,life.getKills());
        }
        return new BurnRateStatistics(history.size(),gaps,potions,pearls,kills);
    }
    public synchronized void resetSession(long time) {
        if(time<0L) throw new IllegalArgumentException("Invalid timestamp");
        activeLife=null;history.clear();eventIds.clear();sessionStartedAt=time;nextLifeNumber=1L;
        sessionGaps=sessionPotions=sessionPearls=sessionKills=completedLives=0;
    }
    public BurnRateSettings getSettings(){return settings;}
    public synchronized int getHistorySize(){return history.size();}
    private void ensureLife(long time){if(activeLife==null)startLife(time);}
    private void addSessionItem(BurnRateItem item,int amount) {
        switch(item){
            case GAP:sessionGaps=add(sessionGaps,amount);break;
            case POTION:sessionPotions=add(sessionPotions,amount);break;
            case PEARL:sessionPearls=add(sessionPearls,amount);break;
            default:throw new IllegalArgumentException("Unsupported item");
        }
    }
    private boolean remember(String id) {
        if(id==null||id.trim().isEmpty()||eventIds.contains(id))return false;
        eventIds.add(id);
        while(eventIds.size()>MAX_EVENT_IDS)eventIds.remove(eventIds.iterator().next());
        return true;
    }
    private static int add(int value,int amount) {
        if(amount>Integer.MAX_VALUE-value)throw new IllegalStateException("Counter overflow");
        return value+amount;
    }
}
