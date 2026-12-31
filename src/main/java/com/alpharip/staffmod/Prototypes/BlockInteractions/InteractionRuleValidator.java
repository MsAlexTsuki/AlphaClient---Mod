package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRuleValidator {
    public InteractionRuleValidation validate(InteractionRule r) {
        java.util.List<String> e=new java.util.ArrayList<String>();
        if(r==null) {
            e.add("Rule required");
            return new InteractionRuleValidation(e);
        }
        if(blank(r.getId()))e.add("Rule id required");
        if(blank(r.getName()))e.add("Rule name required");
        if(r.getAction()==null)e.add("Action required");
        if(r.getDecision()==null)e.add("Decision required");
        if(r.getActorId()==null&&r.getGroup()==null&&r.getWorld()==null&&r.getDimension()==null&&r.getBlockId()==null&&r.getRegionId()==null)e.add("At least one matching condition required");
        return new InteractionRuleValidation(e);
    }
    private boolean blank(String s) {
        return s==null||s.trim().isEmpty();
    }
}
