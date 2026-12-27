package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

public final class ControlCenterResult {
    private final boolean success; private final String message;
    private ControlCenterResult(boolean success,String message){this.success=success;this.message=message;}
    public static ControlCenterResult success(String message){return new ControlCenterResult(true,message);}
    public static ControlCenterResult failure(String message){return new ControlCenterResult(false,message);}
    public boolean isSuccess(){return success;} public String getMessage(){return message;}
}
