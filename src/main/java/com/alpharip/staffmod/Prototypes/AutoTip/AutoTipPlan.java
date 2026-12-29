package com.alpharip.staffmod.autotip;

import java.util.*;
public final class AutoTipPlan {
 private final List<AutoTipRule> dueRules;
 public AutoTipPlan(List<AutoTipRule> rules){dueRules=Collections.unmodifiableList(new ArrayList<AutoTipRule>(rules));}
 public List<AutoTipRule> getDueRules(){return dueRules;} public boolean isEmpty(){return dueRules.isEmpty();}
}
