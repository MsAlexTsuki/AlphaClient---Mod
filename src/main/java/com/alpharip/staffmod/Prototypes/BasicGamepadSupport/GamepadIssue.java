package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

/** Stable configuration or frame diagnostic. */
public final class GamepadIssue {
 private final String code,message;
 public GamepadIssue(String code,String message){this.code=code;this.message=message;}
 public String getCode(){return code;} public String getMessage(){return message;}
 @Override public String toString(){return code+": "+message;}
}
