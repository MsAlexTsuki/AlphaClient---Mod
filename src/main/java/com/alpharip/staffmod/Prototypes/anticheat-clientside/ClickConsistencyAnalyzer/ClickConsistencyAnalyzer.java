package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Compatibility facade preserving the original generic non-negative sample collector. */
public class ClickConsistencyAnalyzer {
 private final List<Long> samples=new ArrayList<Long>();
 public void record(long sample){if(sample>=0L)samples.add(sample);}
 public int getCount(){return samples.size();}
 public List<Long> getSamples(){return Collections.unmodifiableList(new ArrayList<Long>(samples));}
 public double getAverage(){if(samples.isEmpty())return 0.0D;double sum=0.0D;for(Long sample:samples)sum+=sample.longValue();return sum/samples.size();}
 public void clear(){samples.clear();}
}
