package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Compatibility facade preserving the original finite-double sample collector. */
public class ClickDistributionAnalyzer {private final List<Double> values=new ArrayList<Double>();public void addValue(double value){if(!Double.isNaN(value)&&!Double.isInfinite(value))values.add(Double.valueOf(value));}public int getCount(){return values.size();}public List<Double>getValues(){return Collections.unmodifiableList(new ArrayList<Double>(values));}public double getMean(){if(values.isEmpty())return 0.0D;double total=0.0D;for(Double v:values)total+=v.doubleValue();return total/values.size();}public void clear(){values.clear();}}
