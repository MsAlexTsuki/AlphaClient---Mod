package com.alpharip.staffmod.Prototypes.BanDurationReview;
/** Optional manually supplied reference range; never a built-in punishment rule. */
public final class BanDurationGuideline {
 private final String reasonCode; private final BanDuration minimum,recommended,maximum; private final boolean permanentAllowed;
 public BanDurationGuideline(String reasonCode,BanDuration minimum,BanDuration recommended,BanDuration maximum,boolean permanentAllowed){
 this.reasonCode=reasonCode;this.minimum=minimum;this.recommended=recommended;this.maximum=maximum;this.permanentAllowed=permanentAllowed;}
 public String getReasonCode(){return reasonCode;} public BanDuration getMinimum(){return minimum;} public BanDuration getRecommended(){return recommended;}
 public BanDuration getMaximum(){return maximum;} public boolean isPermanentAllowed(){return permanentAllowed;}
 public boolean contains(BanDuration d){if(d==null)return false;if(d.isPermanent())return permanentAllowed;
 if(minimum!=null&&(minimum.isPermanent()||d.getSeconds()<minimum.getSeconds()))return false;
 if(maximum!=null&&(maximum.isPermanent()||d.getSeconds()>maximum.getSeconds()))return false;return true;}
}
