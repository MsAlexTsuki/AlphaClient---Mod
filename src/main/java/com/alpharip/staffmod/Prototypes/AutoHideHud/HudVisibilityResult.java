package com.alpharip.staffmod.autohidehud;

public final class HudVisibilityResult {
    private final HudVisibilityResultCode code; private final String message;
    public HudVisibilityResult(HudVisibilityResultCode code,String message){this.code=code;this.message=message;} public HudVisibilityResultCode getCode(){return code;} public String getMessage(){return message;} public boolean isSuccess(){return code==HudVisibilityResultCode.ADDED||code==HudVisibilityResultCode.UPDATED||code==HudVisibilityResultCode.REMOVED;}
}
