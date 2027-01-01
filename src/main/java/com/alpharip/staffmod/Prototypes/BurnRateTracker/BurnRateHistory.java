package com.alpharip.staffmod.Prototypes.BurnRateTracker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Thread-safe bounded completed-life history, newest first. */
public final class BurnRateHistory {
    private final int capacity;
    private final List<BurnRateLifeSnapshot> lives=new ArrayList<BurnRateLifeSnapshot>();
    public BurnRateHistory(int capacity) {
        if(capacity<1) throw new IllegalArgumentException("Capacity must be positive");
        this.capacity=capacity;
    }
    public synchronized void add(BurnRateLifeSnapshot life) {
        if(life==null || life.isActive()) throw new IllegalArgumentException("Completed life required");
        lives.add(0,life);
        while(lives.size()>capacity) lives.remove(lives.size()-1);
    }
    public synchronized List<BurnRateLifeSnapshot> getNewestFirst() {
        return Collections.unmodifiableList(new ArrayList<BurnRateLifeSnapshot>(lives));
    }
    public synchronized int size(){return lives.size();}
    public synchronized void clear(){lives.clear();}
}
