package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Compatibility facade preserving the original finite-double collector. */
public class ClickIntervalAnalyzer {
 private final List<Double> values=new ArrayList<Double>();
 public synchronized void addValue(double value){if(!Double.isNaN(value)&&!Double.isInfinite(value))values.add(Double.valueOf(value));}
 public synchronized int getCount(){return values.size();}
 public synchronized List<Double> getValues(){return Collections.unmodifiableList(new ArrayList<Double>(values));}
 public synchronized double getMean(){if(values.isEmpty())return 0.0D;double total=0.0D;for(Double v:values)total+=v.doubleValue();return total/values.size();}
 public synchronized void clear(){values.clear();}
 /** Runs the separate timestamp pipeline; legacy values are never reinterpreted. */
 public ClickIntervalResult analyze(ClickIntervalSession session,ClickIntervalSettings settings){return new ClickIntervalService(settings).analyze(session,session==null?0L:session.getCapturedAtMillis());}
}