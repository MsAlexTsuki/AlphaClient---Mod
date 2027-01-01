package com.alpharip.staffmod.Prototypes.CameraPaths;

public final class CameraPathResult {
 private final boolean success;private final CameraPathResultCode code;private final String message;private final CameraPath path;
 public CameraPathResult(boolean success,CameraPathResultCode code,String message,CameraPath path){if(code==null)throw new IllegalArgumentException("Code required.");this.success=success;this.code=code;this.message=message==null?"":message;this.path=path==null?null:path.copy();}
 public boolean isSuccess(){return success;}public CameraPathResultCode getCode(){return code;}public String getMessage(){return message;}public CameraPath getPath(){return path==null?null:path.copy();}
}