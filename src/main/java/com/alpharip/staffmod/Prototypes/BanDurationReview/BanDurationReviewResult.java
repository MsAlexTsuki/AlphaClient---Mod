package com.alpharip.staffmod.Prototypes.BanDurationReview;
public final class BanDurationReviewResult {
 private final boolean successful;private final String message;private final BanDurationReviewRecord record;private final BanDurationReviewValidation validation;
 public BanDurationReviewResult(boolean successful,String message,BanDurationReviewRecord record,BanDurationReviewValidation validation){
 this.successful=successful;this.message=message;this.record=record;this.validation=validation;}
 public boolean isSuccessful(){return successful;}public String getMessage(){return message;}public BanDurationReviewRecord getRecord(){return record;}public BanDurationReviewValidation getValidation(){return validation;}
}
