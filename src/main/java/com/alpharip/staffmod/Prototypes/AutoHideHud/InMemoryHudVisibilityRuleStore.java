package com.alpharip.staffmod.autohidehud;

import java.util.ArrayList; import java.util.Collections; import java.util.LinkedHashMap; import java.util.List; import java.util.Map;

/** Synchronized process-local rule store; no disk or network persistence. */
public final class InMemoryHudVisibilityRuleStore implements HudVisibilityRuleStore {
    private final Map<String,HudVisibilityRule> rules=new LinkedHashMap<String,HudVisibilityRule>();
    public synchronized HudVisibilityRule find(String id){return rules.get(id);} public synchronized List<HudVisibilityRule> list(){return Collections.unmodifiableList(new ArrayList<HudVisibilityRule>(rules.values()));}
    public synchronized boolean add(HudVisibilityRule r){if(r==null||rules.containsKey(r.getId()))return false;rules.put(r.getId(),r);return true;}
    public synchronized boolean update(HudVisibilityRule r){if(r==null||!rules.containsKey(r.getId()))return false;rules.put(r.getId(),r);return true;}
    public synchronized boolean remove(String id){return rules.remove(id)!=null;}
}
