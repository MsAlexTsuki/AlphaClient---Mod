package com.alpharip.staffmod.autowalk;

public final class AutoWalkFormatter { public String format(AutoWalkDecision d){if(d==null)return "No Auto-Walk decision.";return "Auto-Walk: "+d.getCode()+(d.getMatchedConditionKey()==null?"":" ("+d.getMatchedConditionKey()+")");} }
