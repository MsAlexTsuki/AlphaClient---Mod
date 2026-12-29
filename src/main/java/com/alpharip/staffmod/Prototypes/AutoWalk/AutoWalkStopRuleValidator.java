package com.alpharip.staffmod.autowalk;

public final class AutoWalkStopRuleValidator { public boolean isValid(AutoWalkStopRule r){return r!=null&&valid(r.getId())&&valid(r.getConditionKey())&&valid(r.getDescription());} private boolean valid(String s){return s!=null&&!s.trim().isEmpty();} }
