package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRuleRegistry {
    private final java.util.Map<String, InteractionRule> rules=new java.util.LinkedHashMap<String, InteractionRule>();
    private final InteractionRuleValidator validator=new InteractionRuleValidator();
    public synchronized InteractionRuleValidation register(InteractionRule r) {
        InteractionRuleValidation v=validator.validate(r);
        if(!v.isValid())return v;
        if(rules.containsKey(r.getId()))return new InteractionRuleValidation(java.util.Collections.singletonList("Duplicate rule id"));
        rules.put(r.getId(), r);
        return v;
    }
    public synchronized boolean remove(String id) {
        return rules.remove(id)!=null;
    }
    public synchronized java.util.List<InteractionRule> ordered() {
        java.util.List<InteractionRule> out=new java.util.ArrayList<InteractionRule>(rules.values());
        java.util.Collections.sort(out, new java.util.Comparator<InteractionRule>() {
            public int compare(InteractionRule a, InteractionRule b) {
                int p=Integer.compare(b.getPriority(), a.getPriority());return p==0?a.getId().compareTo(b.getId()):p;
            }
        }
        );
        return java.util.Collections.unmodifiableList(out);
    }
    public synchronized void replaceAll(java.util.List<InteractionRule> rs) {
        rules.clear();
        if(rs!=null)for(InteractionRule r:rs)if(validator.validate(r).isValid()&&!rules.containsKey(r.getId()))rules.put(r.getId(), r);
    }
}
