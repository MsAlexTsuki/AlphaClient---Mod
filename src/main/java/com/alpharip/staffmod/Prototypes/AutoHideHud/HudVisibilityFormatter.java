package com.alpharip.staffmod.autohidehud;

public final class HudVisibilityFormatter {
    public String format(HudVisibilityDecision d){if(d==null)return "No visibility decision.";return "HUD decision: "+d.getCode().name()+(d.getMatchedRuleId()==null?"":" (rule: "+d.getMatchedRuleId()+")");}
    public String format(HudVisibilityRule r){if(r==null)return "Invalid rule.";return r.getId()+" | signal="+r.getSignalKey()+" | expected="+r.isExpectedActive()+" | enabled="+r.isEnabled()+" | "+r.getDescription();}
}
