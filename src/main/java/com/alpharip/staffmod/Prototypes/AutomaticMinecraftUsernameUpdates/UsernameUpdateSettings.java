package com.alpharip.staffmod.automaticminecraftusernameupdates;

import java.util.Collections;import java.util.LinkedHashMap;import java.util.Map;
/** Thread-safe local feature toggle and string options. */
public final class UsernameUpdateSettings {
 private boolean enabled=true;private final Map<String,String> options=new LinkedHashMap<String,String>();
 public synchronized boolean isEnabled(){return enabled;} public synchronized void setEnabled(boolean value){enabled=value;}
 public synchronized void setOption(String key,String value){if(key==null||key.trim().isEmpty()||value==null)return;options.put(key.trim(),value);}
 public synchronized void removeOption(String key){if(key!=null)options.remove(key.trim());}
 public synchronized String getOption(String key){return key==null?null:options.get(key.trim());}
 public synchronized Map<String,String> getOptions(){return Collections.unmodifiableMap(new LinkedHashMap<String,String>(options));}
}
