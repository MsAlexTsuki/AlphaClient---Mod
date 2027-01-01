package com.alpharip.staffmod.buttonhoversounds;

import java.util.Collections;import java.util.EnumMap;import java.util.Map;
/** Immutable diagnostic snapshot of settings, mappings and active control. */
public final class ButtonHoverSoundSnapshot {
 private final ButtonHoverSettings settings;private final Map<ButtonHoverCategory,ButtonHoverMapping> mappings;private final ButtonHoverTarget activeTarget;
 public ButtonHoverSoundSnapshot(ButtonHoverSettings s,Map<ButtonHoverCategory,ButtonHoverMapping> m,ButtonHoverTarget t){if(s==null||m==null)throw new IllegalArgumentException("Snapshot data required");settings=s;mappings=Collections.unmodifiableMap(new EnumMap<ButtonHoverCategory,ButtonHoverMapping>(m));activeTarget=t;}
 public ButtonHoverSettings getSettings(){return settings;}public Map<ButtonHoverCategory,ButtonHoverMapping> getMappings(){return mappings;}public ButtonHoverTarget getActiveTarget(){return activeTarget;}
}
