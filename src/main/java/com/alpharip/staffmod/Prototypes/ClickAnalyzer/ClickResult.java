package com.alpharip.staffmod.clickanalyzer;
public final class ClickResult {private final ClickResultCode code;private final String message;public ClickResult(ClickResultCode c,String m){code=c;message=m==null?"":m;}public ClickResultCode getCode(){return code;}public String getMessage(){return message;}public boolean isSuccess(){return code==ClickResultCode.SUCCESS;}}
