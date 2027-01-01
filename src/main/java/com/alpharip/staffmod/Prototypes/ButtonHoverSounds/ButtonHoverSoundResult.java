package com.alpharip.staffmod.buttonhoversounds;

/** Immutable operation result with a concise diagnostic message. */
public final class ButtonHoverSoundResult {
 private final ButtonHoverSoundResultCode code;private final String message;
 public ButtonHoverSoundResult(ButtonHoverSoundResultCode c,String m){if(c==null)throw new IllegalArgumentException("Code required");code=c;message=m==null?"":m;}
 public ButtonHoverSoundResultCode getCode(){return code;}public String getMessage(){return message;}public boolean isPlayed(){return code==ButtonHoverSoundResultCode.PLAYED||code==ButtonHoverSoundResultCode.PREVIEW_PLAYED;}
}
