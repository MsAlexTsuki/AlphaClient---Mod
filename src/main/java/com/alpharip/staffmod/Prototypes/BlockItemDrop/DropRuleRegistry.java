package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRuleRegistry {
    private final java.util.Map<String, DropRule> rules=new java.util.LinkedHashMap<String, DropRule>();
    private final DropRuleValidator validator=new DropRuleValidator();
    public synchronized DropRuleValidation register(DropRule r) {
        DropRuleValidation v=validator.validate(r);
        if(!v.isValid())return v;
        if(rules.containsKey(r.getId()))return new DropRuleValidation(java.util.Collections.singletonList("Duplicate rule id"));
        rules.put(r.getId(), r);
        return v;
    }
    public synchronized boolean remove(String id) {
        return rules.remove(id)!=null;
    }
    public synchronized java.util.List<DropRule> ordered() {
        java.util.List<DropRule> out=new java.util.ArrayList<DropRule>(rules.values());
        java.util.Collections.sort(out, new java.util.Comparator<DropRule>() {
            public int compare(DropRule a, DropRule b) {
                int p=Integer.compare(b.getPriority(), a.getPriority());return p==0?a.getId().compareTo(b.getId()):p;
            }
        }
        );
        return java.util.Collections.unmodifiableList(out);
    }
    public synchronized void replaceAll(java.util.List<DropRule> rs) {
        rules.clear();
        if(rs!=null)for(DropRule r:rs)if(validator.validate(r).isValid()&&!rules.containsKey(r.getId()))rules.put(r.getId(), r);
    }
}
