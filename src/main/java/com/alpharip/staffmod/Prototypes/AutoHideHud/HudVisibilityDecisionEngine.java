package com.alpharip.staffmod.autohidehud;

import java.util.List;

/** Evaluates only explicit rules against caller-supplied signals; it has no HUD renderer. */
public final class HudVisibilityDecisionEngine {
    public HudVisibilityDecision evaluate(boolean enabled,HudVisibilityContext context,List<HudVisibilityRule> rules){
        if(context==null)return new HudVisibilityDecision(HudVisibilityDecisionCode.INVALID_CONTEXT,null,0L);
        if(!enabled)return new HudVisibilityDecision(HudVisibilityDecisionCode.FEATURE_DISABLED,null,context.getTimestamp());
        for(HudVisibilityRule rule:rules){if(rule==null||!rule.isEnabled())continue;for(HudVisibilitySignal signal:context.getSignals())if(signal!=null&&rule.getSignalKey().equals(signal.getKey())&&rule.isExpectedActive()==signal.isActive())return new HudVisibilityDecision(HudVisibilityDecisionCode.HIDE_HUD,rule.getId(),context.getTimestamp());}
        return new HudVisibilityDecision(HudVisibilityDecisionCode.NO_MATCHING_RULE,null,context.getTimestamp());
    }
}
