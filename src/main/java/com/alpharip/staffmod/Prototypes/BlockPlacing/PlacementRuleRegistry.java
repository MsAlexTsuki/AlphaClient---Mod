package com.alpharip.staffmod.prototypes.blockplacing;
/** Unique rules ordered by descending priority and stable ID. */
public final class PlacementRuleRegistry  {
    
     private final java.util.Map<String,PlacementRule> rules=new java.util.LinkedHashMap<String,PlacementRule>();
    
     public synchronized void add(PlacementRule r) {
        if(r==null||rules.containsKey(r.id))throw new IllegalArgumentException("Null or duplicate rule.");
        rules.put(r.id,r);

    }
    
     public synchronized boolean remove(String id) {
        return rules.remove(id)!=null;

    }
    
     public synchronized java.util.List<PlacementRule> ordered() {
        java.util.List<PlacementRule> v=new java.util.ArrayList<PlacementRule>(rules.values());
        java.util.Collections.sort(v,new java.util.Comparator<PlacementRule>() {
            public int compare(PlacementRule a,PlacementRule b) {
                int n=Integer.compare(b.priority,a.priority);
                return n==0?a.id.compareTo(b.id):n;

            }

        });
        return java.util.Collections.unmodifiableList(v);

    }
    
     public synchronized int size() {
        return rules.size();

    }
    
     public synchronized void replace(java.util.List<PlacementRule> next) {
        java.util.Map<String,PlacementRule> old=new java.util.LinkedHashMap<String,PlacementRule>(rules);
        rules.clear();
        try {
            for(PlacementRule r:next)add(r);

        }
        catch(RuntimeException e) {
            rules.clear();
            rules.putAll(old);
            throw e;

        }

    }
    

}
