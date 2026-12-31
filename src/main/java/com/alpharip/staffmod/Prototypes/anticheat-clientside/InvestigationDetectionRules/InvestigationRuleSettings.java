package com.alpharip.staffmod.staffops.ideas;

/** Analysis-only limits; never restricts the original collector. */
public final class InvestigationRuleSettings {
 private final int maximumRules;
 public InvestigationRuleSettings(){this(10000);} public InvestigationRuleSettings(int maximumRules){this.maximumRules=maximumRules;}
 public int getMaximumRules(){return maximumRules;}
}
