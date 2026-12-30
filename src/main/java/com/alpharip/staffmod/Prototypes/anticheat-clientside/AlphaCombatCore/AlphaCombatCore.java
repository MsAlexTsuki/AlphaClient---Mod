package com.alpharip.staffmod.alphacombatcore;

import java.util.ArrayList; import java.util.Collections; import java.util.LinkedHashMap; import java.util.List; import java.util.Map;

/** Compatibility facade for the original AlphaCombatCore string/configuration API. */
public final class AlphaCombatCore {
 public static final String FEATURE_NAME="Alpha Combat Core"; public static final String DESCRIPTION="Aggregates caller-supplied combat records and configurable preferences.";
 private final CombatCoreService service; public AlphaCombatCore(){this(new InMemoryCombatRecordStore());} public AlphaCombatCore(CombatRecordStore store){service=new CombatCoreService(store);}
 public boolean isEnabled(){return service.getSettings().isEnabled();} public void setEnabled(boolean v){service.getSettings().setEnabled(v);} public void setOption(String k,String v){service.getSettings().setOption(k,v);} public String getOption(String k,String f){return service.getSettings().getOption(k,f);} public Map<String,String> getOptions(){return service.getSettings().getOptions();}
 public void record(String v){service.recordText(v);} public List<String> getRecords(){List<String> out=new ArrayList<String>();for(CombatRecord r:service.getRecords())out.add(r.getText());return Collections.unmodifiableList(out);} public List<String> searchRecords(String q){return service.searchText(q);} public void clearRecords(){service.clearRecords();} public CombatCoreService getService(){return service;}
}
