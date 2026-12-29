package com.alpharip.staffmod.autosprint;
public final class AutoSprintDecision { public final AutoSprintDecisionCode code; public final long timestamp; public AutoSprintDecision(AutoSprintDecisionCode c,long t){if(c==null)throw new IllegalArgumentException("code");code=c;timestamp=t;} public boolean shouldSprint(){return code==AutoSprintDecisionCode.ALLOWED;} }
