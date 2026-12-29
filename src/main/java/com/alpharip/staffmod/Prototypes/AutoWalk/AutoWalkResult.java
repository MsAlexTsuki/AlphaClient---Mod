package com.alpharip.staffmod.autowalk;

public final class AutoWalkResult { private final AutoWalkResultCode code; private final String message; public AutoWalkResult(AutoWalkResultCode code,String message){this.code=code;this.message=message;} public boolean isSuccess(){return code==AutoWalkResultCode.SUCCESS;} public AutoWalkResultCode getCode(){return code;} public String getMessage(){return message;} }
