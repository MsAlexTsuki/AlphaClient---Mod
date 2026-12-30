package com.alpharip.staffmod.prototypes.anticheat.clicksequence; import java.util.*;
/** Compatibility facade preserving the original caller-fed value collector API. */
public class ClickSequenceAnalyzer {private final List<Double> values=new ArrayList<Double>();
 public synchronized void addValue(double v){if(!Double.isNaN(v)&&!Double.isInfinite(v))values.add(v);}
 public synchronized int getCount(){return values.size();}
 public synchronized List<Double> getValues(){return Collections.unmodifiableList(new ArrayList<Double>(values));}
 public synchronized double getMean(){if(values.isEmpty())return 0;double s=0;for(Double v:values)s+=v;return s/values.size();}
 public synchronized void clear(){values.clear();}
 public ClickSequenceResult analyze(ClickSequenceInput i){return new ClickSequenceService().analyze(i);}}