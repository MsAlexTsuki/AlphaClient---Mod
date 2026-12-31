package com.alpharip.staffmod.autohidehud;

public final class HudVisibilityRuleValidator {
    public String validate(HudVisibilityRule r){if(r==null)return "Rule is required."; if(blank(r.getId()))return "Rule ID is required."; if(blank(r.getSignalKey()))return "Signal key is required."; if(blank(r.getDescription()))return "Description is required."; return null;}
    private boolean blank(String s){return s==null||s.trim().isEmpty();}
}
