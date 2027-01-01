package com.alpharip.staffmod.buttonhoversounds;

import java.util.Collections;import java.util.EnumMap;import java.util.Map;
/** In-memory prototype repository; no disk or remote writes occur. */
public final class InMemoryButtonHoverSettingsRepository implements ButtonHoverSettingsRepository {
 private ButtonHoverSettings settings=ButtonHoverSettings.defaults();private final EnumMap<ButtonHoverCategory,ButtonHoverMapping> mappings=new EnumMap<ButtonHoverCategory,ButtonHoverMapping>(ButtonHoverCategory.class);
 public synchronized ButtonHoverSettings loadSettings(){return settings;}public synchronized void saveSettings(ButtonHoverSettings s){if(s==null)throw new IllegalArgumentException("Settings required");settings=s;}
 public synchronized Map<ButtonHoverCategory,ButtonHoverMapping> loadMappings(){return Collections.unmodifiableMap(new EnumMap<ButtonHoverCategory,ButtonHoverMapping>(mappings));}
 public synchronized void saveMapping(ButtonHoverMapping m){if(m==null)throw new IllegalArgumentException("Mapping required");mappings.put(m.getCategory(),m);}public synchronized void removeMapping(ButtonHoverCategory c){if(c==null)throw new IllegalArgumentException("Category required");mappings.remove(c);}
}
