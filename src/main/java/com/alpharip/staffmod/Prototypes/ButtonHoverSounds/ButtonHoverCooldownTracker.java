package com.alpharip.staffmod.buttonhoversounds;

import java.util.HashMap;import java.util.Iterator;import java.util.Map;
/** Per-control cooldown gate with bounded stale-entry cleanup. */
public final class ButtonHoverCooldownTracker {
 private final Map<String,Long> lastPlayed=new HashMap<String,Long>();
 public synchronized boolean allow(String key,long now,long cooldown){if(key==null||key.trim().isEmpty()||now<0L||cooldown<0L)throw new IllegalArgumentException("Invalid cooldown input");Long previous=lastPlayed.get(key);if(previous!=null&&(now<previous.longValue()||now-previous.longValue()<cooldown))return false;lastPlayed.put(key,Long.valueOf(now));if(lastPlayed.size()>512){Iterator<Map.Entry<String,Long>> i=lastPlayed.entrySet().iterator();if(i.hasNext()){i.next();i.remove();}}return true;}
 public synchronized void clear(){lastPlayed.clear();}
}
