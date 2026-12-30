package com.alpharip.staffmod.staffops.ideas;
import java.util.*;
public final class KnockbackTracking {
 public static final String FEATURE_NAME="Knockback Tracking", DESCRIPTION="Records knockback events and their measured horizontal and vertical values.";
 private boolean enabled=true; private final Map<String,String> options=new LinkedHashMap<String,String>(); private final List<String> records=new ArrayList<String>();
 public boolean isEnabled(){return enabled;} public void setEnabled(boolean v){enabled=v;}
 public void setOption(String k,String v){if(k==null||k.trim().isEmpty())return;if(v==null)options.remove(k);else options.put(k,v);}
 public String getOption(String k,String f){String v=options.get(k);return v==null?f:v;}
 public Map<String,String> getOptions(){return Collections.unmodifiableMap(new LinkedHashMap<String,String>(options));}
 public void record(String v){if(v!=null)records.add(v);} public List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}
 public List<String> searchRecords(String q){List<String> a=new ArrayList<String>();if(q==null||q.trim().isEmpty())return getRecords();String n=q.toLowerCase(Locale.ROOT);for(String v:records)if(v.toLowerCase(Locale.ROOT).contains(n))a.add(v);return Collections.unmodifiableList(a);}
 public void clearRecords(){records.clear();} public KnockbackTrackingSnapshot createSnapshot(){return new KnockbackTrackingSnapshot(enabled,options,records);}
 public KnockbackTrackingAnalysisResult analyze(){return new KnockbackTrackingAnalysisService().analyze(createSnapshot());}
}