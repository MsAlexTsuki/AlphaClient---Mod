package com.alpharip.staffmod.alphacombatcore;

import java.util.Collections; import java.util.LinkedHashMap; import java.util.Map;

/** Local configurable preferences; no UI or persistence is implied. */
public final class CombatCoreSettings {
 private boolean enabled=true; private final Map<String,String> options=new LinkedHashMap<String,String>();
 public synchronized boolean isEnabled(){return enabled;} public synchronized void setEnabled(boolean v){enabled=v;} public synchronized void setOption(String k,String v){if(k==null||k.trim().isEmpty())return;if(v==null)options.remove(k);else options.put(k,v);} public synchronized String getOption(String k,String fallback){String v=options.get(k);return v==null?fallback:v;} public synchronized Map<String,String> getOptions(){return Collections.unmodifiableMap(new LinkedHashMap<String,String>(options));}
}
