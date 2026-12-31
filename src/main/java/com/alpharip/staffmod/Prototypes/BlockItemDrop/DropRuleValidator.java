package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRuleValidator {
    public DropRuleValidation validate(DropRule r) {
        java.util.List<String> e=new java.util.ArrayList<String>();
        if(r==null) {
            e.add("Rule required");
            return new DropRuleValidation(e);
        }
        if(blank(r.getId()))e.add("Rule id required");
        if(blank(r.getName()))e.add("Rule name required");
        if(r.getDecision()==null)e.add("Decision required");
        if(r.getMinAmount()<1||r.getMaxAmount()<r.getMinAmount())e.add("Invalid amount range");
        if(r.getActorId()==null&&r.getGroup()==null&&r.getWorld()==null&&r.getDimension()==null&&r.getItemId()==null&&r.getRegion()==null&&r.getCategory()==null&&r.getGameMode()==null&&r.getAction()==null&&r.getCause()==null)e.add("At least one match condition required");
        return new DropRuleValidation(e);
    }
    private boolean blank(String s) {
        return s==null||s.trim().isEmpty();
    }
}
