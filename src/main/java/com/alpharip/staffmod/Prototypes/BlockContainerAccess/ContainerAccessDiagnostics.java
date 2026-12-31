package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class ContainerAccessDiagnostics {
    private final boolean enabled;
    private final int rules, audit, regions;
    public ContainerAccessDiagnostics(ContainerAccessPolicy p, int r, int a, int g) {
        enabled=p!=null&&p.isEnabled();
        rules=r;
        audit=a;
        regions=g;
    }
    public boolean isEnabled() {
        return enabled;
    }
    public int getRules() {
        return rules;
    }
    public int getAudit() {
        return audit;
    }
    public int getRegions() {
        return regions;
    }
}
