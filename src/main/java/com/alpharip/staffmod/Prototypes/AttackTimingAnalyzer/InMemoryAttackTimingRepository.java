package com.alpharip.staffmod.attacktiminganalyzer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class InMemoryAttackTimingRepository implements AttackTimingRepository {
    private final int limit;private final List<AttackTimingSample> data=new ArrayList<AttackTimingSample>();
    public InMemoryAttackTimingRepository(int limit){this.limit=Math.max(1,limit);}
    public synchronized void add(AttackTimingSample s){if(s!=null){data.add(s);while(data.size()>limit)data.remove(0);}}
    public synchronized List<AttackTimingSample> snapshot(){return Collections.unmodifiableList(new ArrayList<AttackTimingSample>(data));}
    public synchronized void clear(){data.clear();}
}
