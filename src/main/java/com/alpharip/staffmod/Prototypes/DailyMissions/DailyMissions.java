package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Compatibility copy of the original DailyMissions idea. */
public final class DailyMissions {
 public static final String FEATURE_NAME="Daily Missions";
 public static final String DESCRIPTION="Tracks mission progress and local daily reset keys.";
 private boolean enabled=true;
 private final Map<String,String> options=new LinkedHashMap<String,String>();
 private final List<String> records=new ArrayList<String>();
 private final Map<String,Integer> progress=new LinkedHashMap<String,Integer>();
 public boolean isEnabled(){return enabled;} public void setEnabled(boolean value){enabled=value;}
 public void setOption(String key,String value){if(key==null||key.trim().isEmpty())return;if(value==null)options.remove(key);else options.put(key,value);}
 public String getOption(String key,String fallback){String value=options.get(key);return value==null?fallback:value;}
 public Map<String,String> getOptions(){return Collections.unmodifiableMap(new LinkedHashMap<String,String>(options));}
 public void record(String value){if(value!=null)records.add(value);}
 public List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public List<String> searchRecords(String query){List<String> out=new ArrayList<String>();if(query==null||query.trim().isEmpty())return getRecords();String q=query.toLowerCase(Locale.ROOT);for(String v:records)if(v.toLowerCase(Locale.ROOT).contains(q))out.add(v);return out;}
 public void clearRecords(){records.clear();}
 public void setProgress(String id,int n){if(id!=null)progress.put(id,Math.max(0,n));}
 public int getProgress(String id){Integer n=progress.get(id);return n==null?0:n;}
 public void resetForDay(String key){if(key!=null&&!key.equals(getOption("dayKey",""))){progress.clear();setOption("dayKey",key);}}
}