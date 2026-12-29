package com.alpharip.staffmod.airmovementanalyzer;

public final class AirMovementResult {
    private final AirMovementResultCode code; private final String message;
    public AirMovementResult(AirMovementResultCode code,String message){this.code=code;this.message=message;} public AirMovementResultCode getCode(){return code;} public String getMessage(){return message;} public boolean isAccepted(){return code==AirMovementResultCode.ACCEPTED;}
}
