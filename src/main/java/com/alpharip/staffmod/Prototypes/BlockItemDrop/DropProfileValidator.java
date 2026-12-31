package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropProfileValidator {
    public java.util.List<String> validate(DropProfile p) {
        java.util.List<String> e=new java.util.ArrayList<String>();
        if(p==null) {
            e.add("Profile required");
            return e;
        }
        if(p.getId().trim().isEmpty())e.add("Profile id required");
        if(p.getName().trim().isEmpty())e.add("Profile name required");
        java.util.Set<String> ids=new java.util.HashSet<String>();
        DropRuleValidator v=new DropRuleValidator();
        for(DropRule r:p.getRules()) {
            e.addAll(v.validate(r).getErrors());
            if(r!=null&&!ids.add(r.getId()))e.add("Duplicate rule id: "+r.getId());
        }
        return java.util.Collections.unmodifiableList(e);
    }
}
