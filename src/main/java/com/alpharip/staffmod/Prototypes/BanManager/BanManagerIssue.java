package com.alpharip.staffmod.Prototypes.BanManager;

/** Stable validation diagnostic. */
public final class BanManagerIssue {
    private final String code, message;
    public BanManagerIssue(String code,String message){this.code=code;this.message=message;}
    public String getCode(){return code;} public String getMessage(){return message;}
    @Override public String toString(){return code+": "+message;}
}
