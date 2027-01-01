package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

public final class ModuleManagerActionResult {
    private final boolean success; private final String message;
    private ModuleManagerActionResult(boolean success,String message){this.success=success;this.message=message==null?"":message;}
    public static ModuleManagerActionResult success(String message){return new ModuleManagerActionResult(true,message);}
    public static ModuleManagerActionResult failure(String message){return new ModuleManagerActionResult(false,message);}
    public boolean isSuccess(){return success;} public String getMessage(){return message;}
}