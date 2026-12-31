package com.alpharip.staffmod.prototypes.blockplacing;
/** Permission-gated rule administration. */
public final class PlacementManagementService  {
    private final PlacementPermission permission;
    private final PlacementRuleRegistry rules;
    public PlacementManagementService(PlacementPermission p,PlacementRuleRegistry r) {
        permission=p;
        rules=r;

    }
    public void add(String actor,PlacementRule rule) {
        if(!permission.mayManage(actor))throw new SecurityException("Management denied.");
        rules.add(rule);

    }
    public boolean remove(String actor,String id) {
        if(!permission.mayManage(actor))throw new SecurityException("Management denied.");
        return rules.remove(id);

    }

}
