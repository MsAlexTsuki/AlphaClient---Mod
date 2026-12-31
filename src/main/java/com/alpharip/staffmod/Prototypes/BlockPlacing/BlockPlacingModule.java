package com.alpharip.staffmod.prototypes.blockplacing;
/** Composition root for policy, event, management and audit services. */
public final class BlockPlacingModule  {
    
     private final PlacementRuleRegistry rules=new PlacementRuleRegistry();
    private final PlacementAuditLog audit;
    private final PlacementService service;
    private final PlacementEventBridge bridge;
    private final PlacementManagementService management;
    private final PlacementHistoryService history;
    
     public BlockPlacingModule(PlacementSettings settings,PlacementPermission permission) {
        audit=new InMemoryPlacementAuditLog(settings.getCapacity());
        service=new PlacementService(settings,new PlacementEvaluator(rules,new PlacementRuleMatcher()),permission,audit);
        bridge=new PlacementEventBridge(new PlacementEventAdapter(),service);
        management=new PlacementManagementService(permission,rules);
        history=new PlacementHistoryService(audit);

    }
    
     public PlacementRuleRegistry getRules() {
        return rules;

    }
    public PlacementAuditLog getAudit() {
        return audit;

    }
    public PlacementService getService() {
        return service;

    }
    public PlacementEventBridge getBridge() {
        return bridge;

    }
    public PlacementManagementService getManagement() {
        return management;

    }
    public PlacementHistoryService getHistory() {
        return history;

    }
    

}
