package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

public interface ControlCenterModuleActionHandler {
    ControlCenterResult execute(String moduleId,String actorId,String actionId);
}
