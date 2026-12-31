package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRuleSetValidator {
    public java.util.List<String> validate(DropRuleSet s) {
        java.util.List<String> e=new java.util.ArrayList<String>();
        if(s==null) {
            e.add("Rule set required");
            return e;
        }
        if(s.getId()==null||s.getId().trim().isEmpty())e.add("Rule set ID required");
        java.util.Set<String> ids=new java.util.HashSet<String>();
        DropRuleValidator v=new DropRuleValidator();
        for(DropRule r:s.getRules()) {
            e.addAll(v.validate(r).getErrors());
            if(r!=null&&!ids.add(r.getId()))e.add("Duplicate rule ID: "+r.getId());
        }
        return java.util.Collections.unmodifiableList(e);
    }
}
