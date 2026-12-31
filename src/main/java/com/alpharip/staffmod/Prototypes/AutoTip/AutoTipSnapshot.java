package com.alpharip.staffmod.autotip;

import java.util.*;
public final class AutoTipSnapshot {
 private final boolean enabled; private final List<AutoTipRule> rules; private final List<AutoTipEvent> events;
 public AutoTipSnapshot(boolean e,List<AutoTipRule> r,List<AutoTipEvent> v){enabled=e;rules=Collections.unmodifiableList(new ArrayList<AutoTipRule>(r));events=Collections.unmodifiableList(new ArrayList<AutoTipEvent>(v));}
 public boolean isEnabled(){return enabled;} public List<AutoTipRule> getRules(){return rules;} public List<AutoTipEvent> getEvents(){return events;}
}
