package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.alpharip.staffmod.attacktiminganalyzer.AttackTimingAnalyzerService;

/** Compatibility facade retaining the original public sample API. */
public class AttackTimingAnalyzer {
    private final List<Long> samples = new ArrayList<Long>();
    private final AttackTimingAnalyzerService service = new AttackTimingAnalyzerService();
    public synchronized void record(long sample) {
        if (sample >= 0L) { samples.add(sample); service.record(sample); }
    }
    public synchronized int getCount() { return samples.size(); }
    public synchronized List<Long> getSamples() {
        return Collections.unmodifiableList(new ArrayList<Long>(samples));
    }
    public synchronized double getAverage() {
        if (samples.isEmpty()) return 0.0D;
        double sum=0.0D;
        for (Long sample:samples) sum+=sample.longValue();
        return sum/samples.size();
    }
    public synchronized void clear() { samples.clear(); service.clear(); }
    public synchronized AttackTimingAnalyzerService getService() { return service; }
}
