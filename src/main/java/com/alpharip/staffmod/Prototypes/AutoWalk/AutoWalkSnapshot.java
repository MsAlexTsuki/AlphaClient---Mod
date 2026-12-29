package com.alpharip.staffmod.autowalk;

import java.util.*; public final class AutoWalkSnapshot {
 private final boolean enabled; private final Map<String,String> options; private final List<String> records; private final List<AutoWalkStopRule> stopRules;
 public AutoWalkSnapshot(boolean enabled,Map<String,String> options,List<String> records,List<AutoWalkStopRule> rules){this.enabled=enabled;this.options=Collections.unmodifiableMap(new LinkedHashMap<String,String>(options));this.records=Collections.unmodifiableList(new ArrayList<String>(records));stopRules=Collections.unmodifiableList(new ArrayList<AutoWalkStopRule>(rules));}
 public boolean isEnabled(){return enabled;} public Map<String,String> getOptions(){return options;} public List<String> getRecords(){return records;} public List<AutoWalkStopRule> getStopRules(){return stopRules;}
}
