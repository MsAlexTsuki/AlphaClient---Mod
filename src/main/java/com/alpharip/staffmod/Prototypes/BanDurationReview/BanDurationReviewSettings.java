package com.alpharip.staffmod.Prototypes.BanDurationReview;
public final class BanDurationReviewSettings {
 private final int maximumOpenReviews,maximumHistoryEntries;private final boolean requireReviewerNote;
 public BanDurationReviewSettings(int maximumOpenReviews,int maximumHistoryEntries,boolean requireReviewerNote){
 if(maximumOpenReviews<1||maximumHistoryEntries<1)throw new IllegalArgumentException("Review limits must be positive.");
 this.maximumOpenReviews=maximumOpenReviews;this.maximumHistoryEntries=maximumHistoryEntries;this.requireReviewerNote=requireReviewerNote;}
 public static BanDurationReviewSettings defaults(){return new BanDurationReviewSettings(500,1000,true);}
 public int getMaximumOpenReviews(){return maximumOpenReviews;}public int getMaximumHistoryEntries(){return maximumHistoryEntries;}public boolean isReviewerNoteRequired(){return requireReviewerNote;}
}
