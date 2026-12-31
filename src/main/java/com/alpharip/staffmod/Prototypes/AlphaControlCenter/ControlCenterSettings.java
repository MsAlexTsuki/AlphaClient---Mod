package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

public final class ControlCenterSettings {
    private final boolean showDisabled,showUnavailable,confirmBulkActions;private final int auditLimit;
    public ControlCenterSettings(boolean showDisabled,boolean showUnavailable,boolean confirmBulkActions,int auditLimit){
        this.showDisabled=showDisabled;this.showUnavailable=showUnavailable;this.confirmBulkActions=confirmBulkActions;this.auditLimit=Math.max(25,Math.min(5000,auditLimit));
    }
    public boolean isShowDisabled(){return showDisabled;}public boolean isShowUnavailable(){return showUnavailable;}
    public boolean isConfirmBulkActions(){return confirmBulkActions;}public int getAuditLimit(){return auditLimit;}
    public static ControlCenterSettings defaults(){return new ControlCenterSettings(true,true,true,500);}
}
