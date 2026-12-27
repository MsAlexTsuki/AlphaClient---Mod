package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

public final class ControlCenterModuleSnapshot {
    private final String id,name,description,error; private final ControlCenterCategory category;
    private final ControlCenterModuleStatus status;
    public ControlCenterModuleSnapshot(ControlCenterModule m){
        id=m.getId();name=m.getName();description=m.getDescription();category=m.getCategory();status=m.getStatus();error=m.getError();
    }
    public String getId(){return id;} public String getName(){return name;} public String getDescription(){return description;}
    public ControlCenterCategory getCategory(){return category;} public ControlCenterModuleStatus getStatus(){return status;}
    public String getError(){return error;}
}
