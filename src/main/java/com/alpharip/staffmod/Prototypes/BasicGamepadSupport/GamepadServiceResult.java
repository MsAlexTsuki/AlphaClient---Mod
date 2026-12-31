package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

/** Outcome of one processing attempt. */
public final class GamepadServiceResult {
 private final boolean success;private final String code,message;private final GamepadValidation validation;private final GamepadInputSnapshot snapshot;
 public GamepadServiceResult(boolean success,String code,String message,GamepadValidation validation,GamepadInputSnapshot snapshot){this.success=success;this.code=code;this.message=message;this.validation=validation;this.snapshot=snapshot;}
 public boolean isSuccess(){return success;}public String getCode(){return code;}public String getMessage(){return message;}
 public GamepadValidation getValidation(){return validation;}public GamepadInputSnapshot getSnapshot(){return snapshot;}
}
