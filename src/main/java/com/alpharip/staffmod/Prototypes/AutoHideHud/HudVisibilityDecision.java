package com.alpharip.staffmod.autohidehud;

public final class HudVisibilityDecision {
    private final HudVisibilityDecisionCode code; private final String matchedRuleId; private final long timestamp;
    public HudVisibilityDecision(HudVisibilityDecisionCode code,String matchedRuleId,long timestamp){this.code=code;this.matchedRuleId=matchedRuleId;this.timestamp=timestamp;}
    public HudVisibilityDecisionCode getCode(){return code;} public String getMatchedRuleId(){return matchedRuleId;} public long getTimestamp(){return timestamp;} public boolean shouldHideHud(){return code==HudVisibilityDecisionCode.HIDE_HUD;}
}
