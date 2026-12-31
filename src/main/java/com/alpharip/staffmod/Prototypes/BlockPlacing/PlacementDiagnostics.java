package com.alpharip.staffmod.prototypes.blockplacing;
/** Reports configuration and integration risks. */
public final class PlacementDiagnostics  {
    public java.util.List<String> inspect(PlacementSettings s,PlacementRuleRegistry r,PlacementPermission p) {
        java.util.List<String> out=new java.util.ArrayList<String>();
        if(!s.isEnabled())out.add("Module is disabled.");
        if(r.size()==0)out.add("No rules configured; fallback applies.");
        if(s.getFallback()==PlacementDecision.ALLOW)out.add("Unmatched placements are allowed.");
        if(p instanceof DenyByDefaultPlacementPermission)out.add("Management and bypass are denied by the default provider.");
        out.add("Forge/Minecraft event registration is not included.");
        return java.util.Collections.unmodifiableList(out);

    }

}
