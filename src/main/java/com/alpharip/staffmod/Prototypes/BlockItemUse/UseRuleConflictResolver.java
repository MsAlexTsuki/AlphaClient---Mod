package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseRuleConflictResolver {
    public UseRule resolve(java.util.List<UseRule> source, UseContext c) {
        if(source==null)return null;
        java.util.List<UseRule> list=new java.util.ArrayList<UseRule>(source);
        java.util.Collections.sort(list, new java.util.Comparator<UseRule>() {
            public int compare(UseRule a, UseRule b) {
                int p=Integer.compare(b.getPriority(), a.getPriority());return p==0?a.getId().compareTo(b.getId()):p;
            }
        }
        );
        UseRuleMatcher m=new UseRuleMatcher();
        for(UseRule r:list)if(m.matches(r, c))return r;
        return null;
    }
}
