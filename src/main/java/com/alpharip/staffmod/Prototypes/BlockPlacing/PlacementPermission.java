package com.alpharip.staffmod.prototypes.blockplacing;
public interface PlacementPermission  {
     boolean mayManage(String actorId);
     boolean mayBypass(String actorId,PlacementContext context);

}
