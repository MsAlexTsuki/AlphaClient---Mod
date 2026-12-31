package com.alpharip.staffmod.Prototypes.BlockBreaking;
public final class BlockBreakAdminService {
    private final BlockBreakService service;
    private final BlockBreakPermission permission;
    public BlockBreakAdminService(BlockBreakService s, BlockBreakPermission p) {
        service=s;
        permission=p;
    }
    public BlockBreakRuleValidation add(String actor, BlockBreakRule r) {
        if(permission==null||!permission.mayManage(actor))return new BlockBreakRuleValidation(java.util.Collections.singletonList("Permission denied."));
        return service.registry().add(r);
    }
    public boolean remove(String actor, String id) {
        return permission!=null&&permission.mayManage(actor)&&service.registry().remove(id);
    }
}
