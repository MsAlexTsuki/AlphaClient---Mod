package com.alpharip.staffmod.attacktiminganalyzer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Local analysis service; callers supply all observations explicitly. */
public final class AttackTimingAnalyzerService {
    private final AttackTimingSettings settings;
    private final AttackTimingRepository repository;
    private final List<AttackTimingEvent> history=new ArrayList<AttackTimingEvent>();
    private long sequence;
    public AttackTimingAnalyzerService(){this(AttackTimingSettings.defaults());}
    public AttackTimingAnalyzerService(AttackTimingSettings settings){
        this.settings=settings==null?AttackTimingSettings.defaults():settings;
        repository=new InMemoryAttackTimingRepository(this.settings.getMaxSamples());
    }
    public synchronized boolean record(long value){
        if(value<0)return false;
        AttackTimingSample sample=new AttackTimingSample(++sequence,value,System.currentTimeMillis());
        repository.add(sample);addEvent(new AttackTimingEvent(AttackTimingEvent.Type.RECORDED,sample.getTimestamp(),repository.snapshot().size()));
        return true;
    }
    public synchronized List<AttackTimingSample> snapshot(){return repository.snapshot();}
    public synchronized List<AttackTimingSample> filter(AttackTimingQuery query){
        List<AttackTimingSample> out=new ArrayList<AttackTimingSample>();
        for(AttackTimingSample s:repository.snapshot())if(query==null||query.includes(s))out.add(s);
        return Collections.unmodifiableList(out);
    }
    public synchronized AttackTimingStatistics analyze(){
        List<AttackTimingSample> all=repository.snapshot();int start=Math.max(0,all.size()-settings.getWindowSize());
        return AttackTimingStatistics.calculate(all.subList(start,all.size()));
    }
    public synchronized AttackTimingSequence sequence(){
        List<AttackTimingSample> all=repository.snapshot();int start=Math.max(0,all.size()-settings.getWindowSize());
        return new AttackTimingSequence(all.subList(start,all.size()));
    }
    public synchronized List<AttackTimingEvent> history(){return Collections.unmodifiableList(new ArrayList<AttackTimingEvent>(history));}
    public synchronized void clear(){repository.clear();addEvent(new AttackTimingEvent(AttackTimingEvent.Type.CLEARED,System.currentTimeMillis(),0));}
    private void addEvent(AttackTimingEvent e){history.add(e);while(history.size()>128)history.remove(0);}
}
