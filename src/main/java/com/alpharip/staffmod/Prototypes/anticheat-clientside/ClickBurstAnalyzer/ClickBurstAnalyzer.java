package com.alpharip.staffmod.clickburstanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Original generic non-negative sample collector. Sample units are intentionally unspecified. */
public class ClickBurstAnalyzer {
 private final List<Long> samples=new ArrayList<Long>();
 public void record(long sample){if(sample>=0L)samples.add(sample);}
 public int getCount(){return samples.size();}
 public List<Long> getSamples(){return Collections.unmodifiableList(new ArrayList<Long>(samples));}
 public double getAverage(){if(samples.isEmpty())return 0.0D;double sum=0.0D;for(Long v:samples)sum+=v.longValue();return sum/samples.size();}
 public void clear(){samples.clear();}
}
