package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionProfileValidator {
    public java.util.List<String> validate(InteractionProfile p) {
        java.util.List<String> e=new java.util.ArrayList<String>();
        if(p==null) {
            e.add("Profile required");
            return e;
        }
        if(p.getId().trim().isEmpty())e.add("Profile id required");
        if(p.getName().trim().isEmpty())e.add("Profile name required");
        e.addAll(new InteractionRuleSetValidator().validate(new InteractionRuleSet(p.getId(), p.getRules())));
        return java.util.Collections.unmodifiableList(e);
    }
}
