package com.alpharip.staffmod.autohidehud;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

public final class HudVisibilitySnapshot {
    private final HudVisibilitySettings settings; private final List<HudVisibilityRule> rules; private final List<HudVisibilityEvent> events;
    public HudVisibilitySnapshot(HudVisibilitySettings settings,List<HudVisibilityRule> rules,List<HudVisibilityEvent> events){this.settings=settings;this.rules=Collections.unmodifiableList(new ArrayList<HudVisibilityRule>(rules));this.events=Collections.unmodifiableList(new ArrayList<HudVisibilityEvent>(events));}
    public HudVisibilitySettings getSettings(){return settings;} public List<HudVisibilityRule> getRules(){return rules;} public List<HudVisibilityEvent> getEvents(){return events;}
}
