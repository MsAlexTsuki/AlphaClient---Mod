package com.alpharip.staffmod.Prototypes.Back;
public final class BackResult {
 private final BackResultCode code; private final String message; private final BackRecord record;
 public BackResult(BackResultCode code,String message,BackRecord record){if(code==null)throw new IllegalArgumentException("code");this.code=code;this.message=message==null?"":message;this.record=record;}
 public BackResultCode getCode(){return code;} public String getMessage(){return message;} public BackRecord getRecord(){return record;} public boolean isAccepted(){return code==BackResultCode.ACCEPTED;}
}