package com.alpharip.staffmod.Prototypes.BanDurationReview;
public final class BanDurationReviewIssue {
 private final String code,message;public BanDurationReviewIssue(String code,String message){this.code=code;this.message=message;}
 public String getCode(){return code;}public String getMessage(){return message;}@Override public String toString(){return code+": "+message;}
}
