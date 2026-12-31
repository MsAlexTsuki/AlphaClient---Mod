package com.alpharip.staffmod.autowalk;

import java.util.List; import java.util.Map;
/** Compatibility facade preserving the original Auto-Walk configuration and record API. */
public final class AutoWalk {
 public static final String FEATURE_NAME="Auto-Walk";
 public static final String DESCRIPTION="Stores auto-walk activation and safe stop conditions; movement input integration remains separate.";
 private boolean enabled=true; private final AutoWalkService service;
 public AutoWalk(){this(new AutoWalkService());} public AutoWalk(AutoWalkService service){if(service==null)throw new IllegalArgumentException("service");this.service=service;}
 public boolean isEnabled(){return enabled;} public void setEnabled(boolean value){enabled=value;}
 public void setOption(String key,String value){service.setOption(key,value);} public String getOption(String key,String fallback){return service.getOption(key,fallback);}
 public Map<String,String> getOptions(){return service.getOptions();} public void record(String value){service.record(value);}
 public List<String> getRecords(){return service.getRecords();} public List<String> searchRecords(String query){return service.searchRecords(query);}
 public void clearRecords(){service.clearRecords();} public AutoWalkService getService(){return service;}
}
