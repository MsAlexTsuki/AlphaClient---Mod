package com.alpharip.staffmod.automaticminecraftusernameupdates;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
/** Compatibility facade preserving the original local settings and text-entry API. */
public final class AutomaticMinecraftUsernameUpdates {
 public static final String FEATURE_NAME="Automatic Minecraft Username Updates";
 public static final String DESCRIPTION="Provides a client-side data foundation for tracking caller-supplied Minecraft username observations.";
 private final UsernameUpdateSettings settings=new UsernameUpdateSettings();
 private final List<String> entries=new ArrayList<String>();
 private final UsernameUpdateService updateService=new UsernameUpdateService();
 public boolean isEnabled(){return settings.isEnabled();}
 public void setEnabled(boolean value){settings.setEnabled(value);}
 public synchronized void setSetting(String key,String value){if(key==null||key.trim().isEmpty())return;if(value==null)settings.removeOption(key.trim());else settings.setOption(key.trim(),value);}
 public synchronized String getSetting(String key,String fallback){String value=settings.getOption(key);return value==null?fallback:value;}
 public synchronized Map<String,String> getSettings(){return settings.getOptions();}
 public synchronized void addEntry(String value){if(value!=null&&!value.trim().isEmpty())entries.add(value);}
 public synchronized List<String> getEntries(){return Collections.unmodifiableList(new ArrayList<String>(entries));}
 public synchronized List<String> searchEntries(String query){List<String> result=new ArrayList<String>();if(query==null||query.trim().isEmpty())return getEntries();String q=query.toLowerCase(Locale.ROOT);for(String entry:entries)if(entry.toLowerCase(Locale.ROOT).contains(q))result.add(entry);return Collections.unmodifiableList(result);}
 public synchronized void clearEntries(){entries.clear();}
 public UsernameUpdateResult observeUsername(String accountKey,String username,long observedAt){if(!isEnabled())return UsernameUpdateResult.disabled();return updateService.observe(new UsernameUpdateContext(accountKey,username,observedAt));}
 public UsernameUpdateSnapshot getUpdateSnapshot(){return updateService.snapshot();}
 public UsernameUpdateService getUpdateService(){return updateService;}
}
