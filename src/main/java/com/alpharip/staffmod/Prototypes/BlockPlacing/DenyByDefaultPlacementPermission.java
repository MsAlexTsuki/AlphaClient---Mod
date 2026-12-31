package com.alpharip.staffmod.prototypes.blockplacing;
/** Does not grant management or bypass permissions. */
public final class DenyByDefaultPlacementPermission implements PlacementPermission  {
    
     public boolean mayManage(String id) {
        return false;

    }
    public boolean mayBypass(String id,PlacementContext c) {
        return false;

    }
    

}
