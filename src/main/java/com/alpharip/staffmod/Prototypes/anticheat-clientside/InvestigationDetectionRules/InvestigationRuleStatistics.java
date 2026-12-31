package com.alpharip.staffmod.staffops.ideas;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
/** Immutable descriptive counts for stored rule definitions. */
public final class InvestigationRuleStatistics {
 private final int total,blankNames,blankSignals,blankResponses,exactDuplicates;
 private final Map<String,Integer> names,signals,responses;
 public InvestigationRuleStatistics(int total,int blankNames,int blankSignals,int blankResponses,int exactDuplicates,Map<String,Integer> names,Map<String,Integer> signals,Map<String,Integer> responses){
  this.total=total;this.blankNames=blankNames;this.blankSignals=blankSignals;this.blankResponses=blankResponses;this.exactDuplicates=exactDuplicates;
  this.names=copy(names);this.signals=copy(signals);this.responses=copy(responses);
 }
 private static Map<String,Integer> copy(Map<String,Integer> m){return Collections.unmodifiableMap(new LinkedHashMap<String,Integer>(m==null?Collections.<String,Integer>emptyMap():m));}
 public int getTotal(){return total;} public int getBlankNames(){return blankNames;} public int getBlankSignals(){return blankSignals;} public int getBlankResponses(){return blankResponses;} public int getExactDuplicates(){return exactDuplicates;}
 public Map<String,Integer> getNameCounts(){return names;} public Map<String,Integer> getSignalCounts(){return signals;} public Map<String,Integer> getResponseCounts(){return responses;}
}
