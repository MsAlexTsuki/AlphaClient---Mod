package com.alpharip.staffmod.autosprint;
public final class AutoSprintQuery {public final AutoSprintDecisionCode code;public AutoSprintQuery(AutoSprintDecisionCode c){code=c;}public boolean matches(AutoSprintDecision d){return d!=null&&(code==null||code==d.code);}}
