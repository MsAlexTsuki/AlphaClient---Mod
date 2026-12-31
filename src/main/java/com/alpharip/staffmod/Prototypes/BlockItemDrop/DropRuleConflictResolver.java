package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRuleConflictResolver {
    public DropRule resolve(java.util.List<DropRule> rules, DropContext c) {
        if(rules==null)return null;
        DropRuleMatcher m=new DropRuleMatcher();
        java.util.List<DropRule> sorted=new java.util.ArrayList<DropRule>(rules);
        java.util.Collections.sort(sorted, new java.util.Comparator<DropRule>() {
            public int compare(DropRule a, DropRule b) {
                int p=Integer.compare(b.getPriority(), a.getPriority());return p==0?a.getId().compareTo(b.getId()):p;
            }
        }
        );
        for(DropRule r:sorted)if(m.matches(r, c))return r;
        return null;
    }
}
