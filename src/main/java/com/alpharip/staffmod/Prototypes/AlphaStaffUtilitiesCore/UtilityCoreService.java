package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

import java.util.ArrayList;
import java.util.List;

/** Coordinates discovery, policy-gated execution, snapshots, and local audit history. */
public final class UtilityCoreService {
    private final UtilityModuleRegistry registry;
    private final UtilityAuditLog auditLog = new UtilityAuditLog(500);
    public UtilityCoreService(UtilityModuleRegistry registry) {
        if (registry == null) throw new IllegalArgumentException("registry is required");
        this.registry = registry;
    }
    public UtilityActionResult execute(String moduleId, UtilityAction action, UtilityExecutionContext context) {
        if (moduleId == null || action == null || context == null) return UtilityActionResult.rejected("Missing execution input");
        UtilityModule module = registry.get(moduleId);
        if (module == null) return UtilityActionResult.unavailable("Unknown utility module");
        UtilityActionResult result;
        if (!module.isEnabled()) result = UtilityActionResult.unavailable("Utility module is disabled");
        else if (!context.getAccessPolicy().canExecute(context.getActorId(), module.getDescriptor(), action))
            result = UtilityActionResult.rejected("Access denied by the supplied policy");
        else {
            try { result = module.execute(action, context); }
            catch (RuntimeException ex) { result = UtilityActionResult.failed("Utility action failed"); }
            if (result == null) result = UtilityActionResult.failed("Utility returned no result");
        }
        auditLog.append(new UtilityAuditEntry(module.getDescriptor().getId(), action.getId(),
                context.getActorId(), result.getStatus().name(), context.getRequestedAt()));
        return result;
    }
    public UtilityCoreSnapshot snapshot(boolean enabled) {
        List<UtilityModuleSnapshot> items = new ArrayList<UtilityModuleSnapshot>();
        for (UtilityModule module : registry.getAll())
            items.add(new UtilityModuleSnapshot(module.getDescriptor(), module.getState(), module.isEnabled()));
        return new UtilityCoreSnapshot(enabled, items);
    }
    public UtilityAuditLog getAuditLog() { return auditLog; }
    public UtilitySearchService newSearchService() { return new UtilitySearchService(); }
}
