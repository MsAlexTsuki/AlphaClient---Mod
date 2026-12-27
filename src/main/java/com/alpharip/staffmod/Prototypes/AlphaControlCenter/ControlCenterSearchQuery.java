package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

public final class ControlCenterSearchQuery {
    private final String text; private final ControlCenterCategory category; private final ControlCenterModuleStatus status;
    public ControlCenterSearchQuery(String text,ControlCenterCategory category,ControlCenterModuleStatus status){
        this.text=text==null?"":text.trim().toLowerCase();this.category=category;this.status=status;
    }
    public boolean matches(ControlCenterModule module){
        if(module==null)return false;
        if(category!=null&&category!=module.getCategory())return false;
        if(status!=null&&status!=module.getStatus())return false;
        return text.isEmpty()||module.getName().toLowerCase().contains(text)||module.getId().toLowerCase().contains(text)||module.getDescription().toLowerCase().contains(text);
    }
    public static ControlCenterSearchQuery all(){return new ControlCenterSearchQuery("",null,null);}
}
