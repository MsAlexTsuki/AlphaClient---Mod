package com.alpharip.staffmod.autowalk;

import java.util.*; public final class AutoWalkService {
 private final AutoWalkOptionStore options; private final AutoWalkRecordStore records;
 public AutoWalkService(){this(new InMemoryAutoWalkOptionStore(),new InMemoryAutoWalkRecordStore());}
 public AutoWalkService(AutoWalkOptionStore o,AutoWalkRecordStore r){if(o==null||r==null)throw new IllegalArgumentException("stores");options=o;records=r;}
 public void setOption(String key,String value){options.put(key,value);} public String getOption(String key,String fallback){String value=options.get(key);return value==null?fallback:value;}
 public Map<String,String> getOptions(){return options.snapshot();} public void record(String value){records.add(value);}
 public List<String> getRecords(){return values(records.list());} public List<String> searchRecords(String q){return values(records.search(q));} public void clearRecords(){records.clear();}
 public AutoWalkSnapshot snapshot(boolean enabled,List<AutoWalkStopRule> rules){return new AutoWalkSnapshot(enabled,getOptions(),getRecords(),rules==null?Collections.<AutoWalkStopRule>emptyList():rules);}
 private List<String> values(List<AutoWalkRecord> source){List<String> out=new ArrayList<String>();for(AutoWalkRecord r:source)out.add(r.getValue());return Collections.unmodifiableList(out);}
}
