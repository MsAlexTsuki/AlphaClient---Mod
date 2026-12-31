package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRuleSetValidator {
    public java.util.List<String> validate(InteractionRuleSet s) {
        java.util.List<String> e=new java.util.ArrayList<String>();
        if(s==null) {
            e.add("Rule set required");
            return e;
        }
        if(s.getId()==null||s.getId().trim().isEmpty())e.add("Rule set id required");
        java.util.Set<String> ids=new java.util.HashSet<String>();
        InteractionRuleValidator v=new InteractionRuleValidator();
        for(InteractionRule r:s.getRules()) {
            e.addAll(v.validate(r).getErrors());
            if(r!=null&&!ids.add(r.getId()))e.add("Duplicate rule id: "+r.getId());
        }
        return java.util.Collections.unmodifiableList(e);
    }
}
